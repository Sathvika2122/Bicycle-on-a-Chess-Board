# Team 3 #
# Computer Graphics Project 

|---------- Team members -----|----------|
|           Name              | WIU ID   |
|-----------------------------|----------|
|   Sathvika Kumbham          | 924282415|
|   Charan Teja Balina        | 923167583|
|   Dinesh Cherukuru          | 924208669|
|-----------------------------|----------|
## Project Overview

This project has animation where a bicycle journeys across a 3D chessboard, sharing the scene with animated chess pieces, dynamic lighting, and interactive controls. Built entirely with OpenGL 4 (JOGL + JOML + GLSL), it demonstrates key computer graphics concepts like object transformations, shading, animation, and shadow mapping.

## Features Implemented

### Bicycle Movement

- **Initial Trajectory:** Bicycle starts off moving diagonally across the board.
- **Edge Wrapping:** Upon reaching a board edge, the bicycle reappears on the opposite side, ensuring continuous motion.
- **Speed Control:**  
  - Press `1`: Gradually slows down the bicycle until it halts.  
  - Press `2`: Gradually increases speed to a set maximum.

## Turning Mechanism

- Press `3`: Gradually turns the bicycle to the left.
- Press `4`: Gradually turns the bicycle to the right.
- Includes steering wheel/front wheel rotation tied to direction change.

### Chess Piece Animation

- Two chess pieces (including a knight) continuously move around the board.
- **Legal Movement Only:**
  - Knight performs L-shaped hops with appropriate height and position change.
  - Other pieces move in standard, valid chess patterns.
  - All movement remains within board boundaries.

### Lighting

- Press `R`: Light source starts rotating in a circular path above the board.
- Dynamically affects object illumination to showcase shading effects.

### Skybox Environment

- Full skybox surrounds the board, enhancing visual immersion.

### Camera & Controls

| Action            | Key        |
|-------------------|------------|
| Rotate Camera     | Arrow Keys |
| Zoom In / Out     | Z / X      |
| Toggle Mesh View  | L          |
| Switch Texture    | T          |

### Shadows

- Shadow mapping implemented.
- Bicycle and chess pieces cast realistic shadows on board and each other.

## Technologies & Tools

- **Language:** Java  
- **Graphics Library:** JOGL (OpenGL 4)  
- **Math Library:** JOML  
- **Shaders:** GLSL (Vertex & Fragment)   

## Implementation Steps

1. **Model Integration:** Loaded bicycle and chess piece models using `.obj` readers.
2. **Bicycle Dynamics:**  
   - Applied wheel rotation tied to bicycle movement.  
   - Implemented scene-relative diagonal translation.
   - Developed realistic turning mechanics.
3. **Chess Animation:**  
   - Implemented rule-compliant random movement logic.
4. **Lighting & Shadowing:**  
   - Integrated Gouraud shading.  
   - Added two-pass shadow mapping with depth textures.
5. **Skybox & Visual Polish:**  
   - Cubemap textures for immersive background.
6. **Interaction:**  
   - Mapped full keyboard input for simulation control.

## Output Preview

A red bicycle, with rotating wheels and dynamic shadows, traverses a giant chessboard surrounded by animated pieces and a glowing skybox, all while the camera smoothly orbits and zooms.

## How to Run

1. Make sure you have:
   - JOGL 4 libraries
   - JOML
   - GLSL shader files
2. Compile and run using your IDE (e.g., jGRASP).
3. Keyboard controls (as described above).

## Final Notes

This project showcases a creative synthesis of animation, interactivity, and 3D graphics principles. It's an imaginative implementation meant to demonstrate both technical understanding and artistic design in real-time rendering.
