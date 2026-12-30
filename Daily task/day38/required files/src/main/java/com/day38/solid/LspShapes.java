package com.day38.solid;

// LSP: Square and Rectangle both implement Shape instead of Square extending Rectangle
public class LspShapes {

    public interface Shape {
        int area();
    }

    public record Rectangle(int width, int height) implements Shape {
        @Override
        public int area() {
            return width * height;
        }
    }

    public record Square(int side) implements Shape {
        @Override
        public int area() {
            return side * side;
        }
    }
}
