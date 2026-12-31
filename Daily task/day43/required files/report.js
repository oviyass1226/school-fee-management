export const transformAndSummarise = (records) => {
  const grouped = records.reduce((acc, item) => {
    const key = item.className || 'Unassigned';
    if (!acc[key]) {
      acc[key] = { className: key, count: 0, totalFee: 0 };
    }
    acc[key].count += 1;
    acc[key].totalFee += Number(item.amount || 0);
    return acc;
  }, {});

  const summary = Object.values(grouped).sort(
    (a, b) => b.totalFee - a.totalFee
  );
  const grandTotal = summary.reduce((sum, row) => sum + row.totalFee, 0);

  return { summary, grandTotal };
};

const SAMPLE_DATA = [
  { className: 'Grade 5', amount: 12000 },
  { className: 'Grade 5', amount: 12000 },
  { className: 'Grade 6', amount: 15000 },
  { className: 'Grade 4', amount: 10000 }
];

const run = async () => {
  const apiUrl =
    process.env.API_URL || 'http://localhost:8080/api/fees/structures';
  let data = SAMPLE_DATA;

  try {
    const response = await fetch(apiUrl);
    if (response.ok) {
      data = await response.json();
    }
  } catch {
    console.warn('Spring Boot API not reachable; using sample JSON data.');
  }

  const { summary, grandTotal } = transformAndSummarise(data);
  console.log('=== Fee Summary Report ===');
  summary.forEach(({ className, count, totalFee }) => {
    console.log(`${className}: ${count} item(s), Total = ${totalFee}`);
  });
  console.log(`Grand Total: ${grandTotal}`);
};

if (process.argv[1]?.endsWith('report.js')) {
  run();
}
