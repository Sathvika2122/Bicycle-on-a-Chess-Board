/*
Team 3 

Sathvika Kumbham     
Charan Teja Balina    
Dinesh Cherukuru 
   
*/
package code;
import java.io.*;
import java.lang.Math;
import java.nio.*;
import javax.swing.*;
import static com.jogamp.opengl.GL4.*;
import com.jogamp.opengl.*;
import com.jogamp.opengl.awt.GLCanvas;
import com.jogamp.opengl.util.texture.*;
import com.jogamp.common.nio.Buffers;
import org.joml.*;
import java.nio.*;
import java.lang.Math;
import javax.swing.*;
import static com.jogamp.opengl.GL4.*;
import com.jogamp.opengl.*;
import com.jogamp.opengl.awt.GLCanvas;
import com.jogamp.opengl.util.*;
import com.jogamp.common.nio.Buffers;
import com.jogamp.opengl.GLContext;
import org.joml.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.List;
import java.util.ArrayList;


public class Code extends JFrame implements GLEventListener,KeyListener
{	

   private int numBoardVertices;
   float Y_AXIS=0.0f;
   float X_AXIS=0.0f;
   float ZOOM_IN,ZOOM_OUT;
   float KNIGHT_IN,KNIGHT_OUT;
   float ROTATION;
   boolean TEXTURE=false;
   boolean GLLINE;
   boolean MOTION;
   boolean MOTION1;
   boolean MOTION2;
   boolean MOTION3=false;
   float X=0.0f;
   float Y=0.0F;
   float Z=0.0f;
   int COUNT=0;
   ImportedModel Board;
	int BoardTexture;
   int sky;
   private int mvLoc;
   private int skyboxTexture;
   float CIRCLE=0.0f;
   boolean ROTATELIGHT=false;
   int numCycel1Vertices;
   int numCycel2Vertices;
   int numCycel3Vertices;
   int numCycel4Vertices;
   float TRANSLATE=-2.0f;
   float TRANSLATE1=-2.0f;
   float ROTATE=0.0f;
   float ORIGINX=0.0f;
   float ORIGINZ=0.0f;
   float ORBIT=0.0f;
   boolean ORBIT_LIGHT=false;
   float knight1=-0.55f;
   float knight2;
   float knight3=-0.2f;
   float KNIGHTCONDITION=0.0f;
   boolean initialZ=true;
   boolean initialX=true;
   boolean finalZ=false;
   boolean finalX=false;
   int RookNumVert;
   float rook1=-0.25f;
   float rook2;
   float rook3=0.2f;
   float steer=0.0f;
   
   	private float rotate1=0.0f;
   private float rotate2=0.0f;
   
   private float increment1=0.09f;
   private float increment2=0.09f;
   private float increment3=0.0f;
   private float increment4=0.0f;
   boolean queenMoving = false;
    float tileSize = 1.0f;
float tileOffsetX = -1.0f;
float tileOffsetZ = -1.0f;
int queenRow = 4; // Start in center
int queenCol = 4;
float qx =0;// -17.5f + queenCol * 5.0f;
float qy =0.2f;// 0f;
float qz = 0;//-17.5f + queenRow * 5.0f;
float qTargetX = tileOffsetX  + queenCol * 0.4f;//-17.5f + queenCol * 0.4f;//-0.7f + queenCol * 0.4f;
float qTargetZ = tileOffsetZ + queenRow * 0.4f;//-17.5f + queenRow * 0.4f;//-0.7f + queenRow * 0.4f;
float qStartX, qStartZ;
long qStartTime;
boolean moveRookLeft = false;
boolean moveRookRight = false;
boolean moveRookUp = false;
boolean moveRookDown = false;

float rookX = -4.0f, rookZ = 3.5f;
float rookY=0.0f;
float knightX=-3.25f;
 float knightY =0.0f; 
 float knightZ =2.5f ;
int rookRow, rookCol;
long rookMovePauseDuration = 500; 
long lastMoveTime = 0;
int rookIndex = 0;
boolean rookMoving = false;
long rookStartTime = 0;
float rookStartX = 0, rookStartZ = 0, rookTargetX = 0, rookTargetZ = 0;
float rookMoveDuration = 5.0f;



   private GLCanvas myCanvas;
	private int renderingProgram1, renderingProgram2;
	private int vao[] = new int[1];
	private int vbo[] = new int[25];

	// model stuff
	private ImportedModel pyramid;
	private Torus myTorus;
	private int numPyramidVertices, numTorusVertices, numTorusIndices;
	
	// location of torus, pyramid, light, and camera
	private Vector3f torusLoc = new Vector3f(1.6f, 0.0f, -0.3f);
	private Vector3f pyrLoc = new Vector3f(-1.0f, 0.1f, 0.3f);
	private Vector3f cameraLoc = new Vector3f(0.0f, 0.2f, 6.0f);
// 	private Vector3f lightLoc = new Vector3f(-3.8f, 2.2f, 6.5f);
	private Vector3f lightLoc = new Vector3f(2.8f, 7.0f, 2.5f);
   
	
	// white light properties
	private float[] globalAmbient = new float[] { 0.7f, 0.7f, 0.7f, 1.0f };
	private float[] lightAmbient = new float[] { 0.0f, 0.0f, 0.0f, 1.0f };
	private float[] lightDiffuse = new float[] { 1.0f, 1.0f, 1.0f, 1.0f };
	private float[] lightSpecular = new float[] { 1.0f, 1.0f, 1.0f, 1.0f };
		
	// gold material
	private float[] GmatAmb = Utils.goldAmbient();
	private float[] GmatDif = Utils.goldDiffuse();
	private float[] GmatSpe = Utils.goldSpecular();
	private float GmatShi = Utils.goldShininess();
	
	// bronze material
	private float[] BmatAmb = Utils.bronzeAmbient();
	private float[] BmatDif = Utils.bronzeDiffuse();
	private float[] BmatSpe = Utils.bronzeSpecular();
	private float BmatShi = Utils.bronzeShininess();
	
	private float[] thisAmb, thisDif, thisSpe, matAmb, matDif, matSpe;
	private float thisShi, matShi;
	
	// shadow stuff
	private int scSizeX, scSizeY;
	private int [] shadowTex = new int[1];
	private int [] shadowBuffer = new int[1];
	private Matrix4f lightVmat = new Matrix4f();
	private Matrix4f lightPmat = new Matrix4f();
	private Matrix4f shadowMVP1 = new Matrix4f();
	private Matrix4f shadowMVP2 = new Matrix4f();
	private Matrix4f b = new Matrix4f();
   float speed=0.13f;
	// allocate variables for display() function
	private FloatBuffer vals = Buffers.newDirectFloatBuffer(16);
	private Matrix4f pMat = new Matrix4f();  // perspective matrix
	private Matrix4f vMat = new Matrix4f();  // view matrix
	private Matrix4f mMat = new Matrix4f();  // model matrix
	private Matrix4f mvMat = new Matrix4f(); // model-view matrix
	private Matrix4f invTrMat = new Matrix4f(); // inverse-transpose
	private int mLoc, vLoc, pLoc, nLoc, sLoc;
	private int globalAmbLoc, ambLoc, diffLoc, specLoc, posLoc, mambLoc, mdiffLoc, mspecLoc, mshiLoc;
	private float aspect;
	private Vector3f currentLightPos = new Vector3f();
	private float[] lightPos = new float[3];

	public Code()
	{	setTitle("Chapter8 - program 1");
		setSize(800, 800);
		myCanvas = new GLCanvas();
		myCanvas.addGLEventListener(this);
      myCanvas.addKeyListener(this);
      myCanvas.setFocusable(true);
		this.add(myCanvas);
		this.setVisible(true);
		Animator animator = new Animator(myCanvas);
		animator.start();
	}


  void CHANGETEXTURE()
   {
   
      
      if(TEXTURE)
      BoardTexture = Utils.loadTexture("BOARD2.jpg");
      else
      BoardTexture = Utils.loadTexture("BOARD1.jpg");
   }

   
   void CHANGELINE(GL4 gl)
   {
      if(GLLINE)
      gl.glPolygonMode(GL_FRONT_AND_BACK, GL_LINE);
      else
      gl.glPolygonMode(GL_FRONT_AND_BACK, GL_FILL);
   }



   public void keyPressed(KeyEvent e) 
   {
   
        if (e.getKeyCode()==KeyEvent.VK_LEFT)
        Y_AXIS=Y_AXIS+0.1f;
        if (e.getKeyCode()==KeyEvent.VK_RIGHT)
        Y_AXIS=Y_AXIS-0.1f;
        if (e.getKeyCode()==KeyEvent.VK_UP)
        X_AXIS=X_AXIS+0.1f;
        if (e.getKeyCode()==KeyEvent.VK_DOWN)
        X_AXIS=X_AXIS-0.1f;
        if(e.getKeyCode()==90)
        ZOOM_IN=ZOOM_IN+0.3f;
        if(e.getKeyCode()==88)
        ZOOM_IN=ZOOM_IN-0.3f;
        if(e.getKeyCode()==81)
        KNIGHT_IN=KNIGHT_IN-0.3f;
        if(e.getKeyCode()==87)
        KNIGHT_OUT=KNIGHT_OUT+0.3f;
        if(e.getKeyCode()==84)
        TEXTURE=!TEXTURE;
        if(e.getKeyCode()==76)
        GLLINE=!GLLINE;
        if(e.getKeyCode()==77)
        {
        MOTION=true; 
        MOTION1=true;
        MOTION2=true;
        MOTION3=false;
        COUNT++;
        }
        if(e.getKeyChar()=='r')
        ORBIT_LIGHT=!ORBIT_LIGHT; 
        if(e.getKeyChar()=='1')
        {
        if(speed > 0.0f)
        speed = speed - 0.1f;
        if( speed <0.0f )
        speed =0.0f;
        }
        if(e.getKeyChar()=='2')
        {
        
        speed = speed + 0.1f;
        if( speed >0.6f )
        speed =0.6f;
        }
        if(e.getKeyChar()=='3')
        {
        steer += 0.1f;
        }
        if(e.getKeyChar()=='4')
        {
        steer -= 0.1f;
        }
    }
    
       
    public void keyReleased(KeyEvent e) 
    {
    
    switch (e.getKeyCode()) {
    case KeyEvent.VK_LEFT:
        moveRookLeft = false;
        break;
    case KeyEvent.VK_RIGHT:
        moveRookRight = false;
        break;
    case KeyEvent.VK_UP:
        moveRookUp = false;
        break;
    case KeyEvent.VK_DOWN:
        moveRookDown = false;
        break;
}

       //System.out.println("keyReleased");
    }
    
    public void keyTyped(KeyEvent e) 
    {
       // System.out.println("keyTyped");
    }    

      List<float[]> rookMoves = List.of(
    new float[]{-4.0f,  3.5f, 5, -3},
    new float[]{ 2.25f,  3.5f, 5,  3},
    new float[]{ 2.25f, -3.0f, -2, 3},
    new float[]{-4.0f, -3.0f, -2, -3}
);

 void startRookMove() {
    float[] move = rookMoves.get(rookIndex);
    rookStartX = rookX;
    rookStartZ = rookZ;
    rookTargetX = move[0];
    rookTargetZ = move[1];
    rookRow = (int) move[2];
    rookCol = (int) move[3];

    rookStartTime = System.currentTimeMillis();
    rookMoving = true;

    rookIndex = (rookIndex + 1) % rookMoves.size(); // loop around
}
void updateRook() {
  if (!rookMoving && (System.currentTimeMillis() - lastMoveTime) >= rookMovePauseDuration){
startRookMove(); 

}
    if (rookMoving) {
        float elapsed = (System.currentTimeMillis() - rookStartTime) / 1000.0f;
        if (elapsed < rookMoveDuration) {
            float t = elapsed / rookMoveDuration;
            rookX = rookStartX + (rookTargetX - rookStartX) * t;
            rookZ = rookStartZ + (rookTargetZ - rookStartZ) * t;
        } else {
            rookX = rookTargetX;
            rookZ = rookTargetZ;
            rookMoving = false;
              lastMoveTime = System.currentTimeMillis();
        }
    }
}
// List of knight move coordinates
List<float[]> knightMoves = List.of(
    new float[]{-3.25f, 2.5f, 4, -2},
    new float[]{-2.25f, 0.75f, 2, -1},
    new float[]{-0.5f, -1.0f, 0, 0},
    new float[]{-2.25f, 0.75f, 2, -1}
);


long knightMovePauseDuration = 500; 
long knightLastMoveTime = 0;
int knightIndex = 0;
boolean knightMoving = false;
long knightStartTime = 0;
float knightStartX = 0, knightStartZ = 0, knightTargetX = 0, knightTargetZ = 0;
float knightMoveDuration = 3.0f; 
void updateKnight() {
       if (!knightMoving && (System.currentTimeMillis() - knightLastMoveTime) >= knightMovePauseDuration) {
        startKnightMove();     }

       if (knightMoving) {
        float elapsed = (System.currentTimeMillis() - knightStartTime) / 1000.0f;
        if (elapsed < knightMoveDuration) {
             float t = elapsed / knightMoveDuration;
            knightX = knightStartX + (knightTargetX - knightStartX) * t;
            knightZ = knightStartZ + (knightTargetZ - knightStartZ) * t;
            knightY = (float)(-0.85 * Math.pow(elapsed - knightMoveDuration / 2f, 2) + 2);
        } else {
                       knightX = knightTargetX;
            knightZ = knightTargetZ;
            knightMoving = false;
            knightLastMoveTime = System.currentTimeMillis();        
              }
    }
}

void startKnightMove() {
    float[] move = knightMoves.get(knightIndex);
    knightStartX = knightX;
    knightStartZ = knightZ;
    knightTargetX = move[0];
    knightTargetZ = move[1];

    knightStartTime = System.currentTimeMillis();
    knightMoving = true;

    knightIndex = (knightIndex + 1) % knightMoves.size();
}

	public void display(GLAutoDrawable drawable)
	{	GL4 gl = (GL4) GLContext.getCurrentGL();
		gl.glClear(GL_COLOR_BUFFER_BIT);
		gl.glClear(GL_DEPTH_BUFFER_BIT);
      
         
         
      Vector3f origin = new Vector3f(0.0f, 2.0f, 0.0f);
      
      Vector3f up = new Vector3f(ORIGINX, 1.0f, ORIGINZ);
      if(ORBIT_LIGHT)
      {
      ORBIT=ORBIT+0.0003f;
      lightLoc.rotateAxis((ORBIT), 0.0f, 1.0f, 0.0f);
      }
      





  updateRook();
  updateKnight();
      
//       if(initialX)
//       {
//       if(knight1<1.2f)
//       knight1 += 0.02f;
//       if(knight1>1.2f)
//       {
//       initialX=false;
//       finalX=true;
//       knight1=1.2f;
//       }
//       }

      


      
      if(TRANSLATE<3.0f)
      {
       TRANSLATE+=speed;
       TRANSLATE1+=speed;
      }
      else
      {
      TRANSLATE=-2.5f;
      TRANSLATE1=-2.5f;
      } 
      
      ROTATE+=0.01f;
      
      gl.glUseProgram(sky);
		
		mMat.identity().setTranslation(cameraLoc.x(), cameraLoc.y(), cameraLoc.z());
		
		mvMat.identity();
		mvMat.mul(vMat);
		mvMat.mul(mMat);
      mvMat.scale(50.0f,50.0f,50.0f);
		
		mvLoc = gl.glGetUniformLocation(sky, "mv_matrix");
		pLoc = gl.glGetUniformLocation(sky, "p_matrix");
		gl.glUniformMatrix4fv(mvLoc, 1, false, mvMat.get(vals));
		gl.glUniformMatrix4fv(pLoc, 1, false, pMat.get(vals));
				
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[8]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[9]);
		gl.glVertexAttribPointer(1, 2, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(1);
		
		gl.glActiveTexture(GL_TEXTURE0);
		gl.glBindTexture(GL_TEXTURE_2D, skyboxTexture);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);	     // cube is CW, but we are viewing the inside
		gl.glDisable(GL_DEPTH_TEST);
		gl.glDrawArrays(GL_TRIANGLES, 0, 36);
		gl.glEnable(GL_DEPTH_TEST);
      
      
      
      
		
		currentLightPos.set(lightLoc);
		
		lightVmat.identity().setLookAt(currentLightPos, origin, up);	// vector from light to origin
		lightPmat.identity().setPerspective((float) Math.toRadians(60.0f), aspect, 0.4f, 1000.0f);

		gl.glBindFramebuffer(GL_FRAMEBUFFER, shadowBuffer[0]);
		gl.glFramebufferTexture(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, shadowTex[0], 0);
	
		gl.glDrawBuffer(GL_NONE);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glEnable(GL_POLYGON_OFFSET_FILL);	//  for reducing
		gl.glPolygonOffset(6.0f, 8.0f);		//  shadow artifacts
      
      

      
      

		passOne();
		
		gl.glDisable(GL_POLYGON_OFFSET_FILL);	// artifact reduction, continued
		
		gl.glBindFramebuffer(GL_FRAMEBUFFER, 0);
		gl.glActiveTexture(GL_TEXTURE0);
		gl.glBindTexture(GL_TEXTURE_2D, shadowTex[0]);
	
		gl.glDrawBuffer(GL_FRONT);
		
		passTwo();
      
      CHANGETEXTURE();
      CHANGELINE(gl);
	}
   

   
   
//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	public void passOne()
	{	GL4 gl = (GL4) GLContext.getCurrentGL();
	
		gl.glUseProgram(renderingProgram1);

		// draw the torus
		
		mMat.identity();
		mMat.translate(torusLoc.x(), torusLoc.y(), torusLoc.z());
		mMat.rotateX((float)Math.toRadians(25.0f));
		
		shadowMVP1.identity();
		shadowMVP1.mul(lightPmat);
		shadowMVP1.mul(lightVmat);
		shadowMVP1.mul(mMat);
		sLoc = gl.glGetUniformLocation(renderingProgram1, "shadowMVP");
		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP1.get(vals));
// 		
// 		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[0]);
// 		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
// 		gl.glEnableVertexAttribArray(0);	
	
		gl.glClear(GL_DEPTH_BUFFER_BIT);
		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);

// 		gl.glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, vbo[4]);
// 		gl.glDrawElements(GL_TRIANGLES, numTorusIndices, GL_UNSIGNED_INT, 0);

		// draw the pyramid
		
		mMat.identity();
          mMat.translate(knightX , knightY , knightZ );
      // mMat.translate((float)Math.sin(knight1), (float)Math.sin(knight2), knight3);
      mMat.scale(0.1f,0.1f,0.1f);

		shadowMVP1.identity();
		shadowMVP1.mul(lightPmat);
		shadowMVP1.mul(lightVmat);
		shadowMVP1.mul(mMat);

		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP1.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[1]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);
	
		gl.glDrawArrays(GL_TRIANGLES, 0, numPyramidVertices);
      
      
      
      
      //rook
      
      mMat.identity();
		     mMat.translate(rookX, rookY, rookZ); // assuming rookY is static or 0

      mMat.scale(2.0f,2.0f,2.0f);
 

		shadowMVP1.identity();
		shadowMVP1.mul(lightPmat);
		shadowMVP1.mul(lightVmat);
		shadowMVP1.mul(mMat);

		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP1.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[18]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);
	
		gl.glDrawArrays(GL_TRIANGLES, 0, RookNumVert);

      
      

      
      //Board
      
		
		mMat.identity();
		mMat.translate(pyrLoc.x(), pyrLoc.y()+0.0f, pyrLoc.z()); 
      mMat.scale(4.0f,1.0f,4.0f);

		shadowMVP1.identity();
		shadowMVP1.mul(lightPmat);
		shadowMVP1.mul(lightVmat);
		shadowMVP1.mul(mMat);

		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP1.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[5]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[7]);
		gl.glVertexAttribPointer(2, 2, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(2);

		gl.glActiveTexture(GL_TEXTURE1);
		gl.glBindTexture(GL_TEXTURE_2D, BoardTexture);
      gl.glDisable(GL_CULL_FACE);
 
 		// gl.glEnable(GL_CULL_FACE);
 		// gl.glFrontFace(GL_CCW);
 		gl.glEnable(GL_DEPTH_TEST);
 		gl.glDepthFunc(GL_LEQUAL);
	
		gl.glDrawArrays(GL_TRIANGLES, 0,  Board.getNumVertices());
      
      //////////////////////////////// cycle1 
      
      mMat.identity();
		mMat.translate(pyrLoc.x()+TRANSLATE+speed, pyrLoc.y(), pyrLoc.z()+TRANSLATE1+speed);
      mMat.rotateY((float)0.8);
      mMat.scale(0.2f,0.2f,0.2f);

		shadowMVP1.identity();
		shadowMVP1.mul(lightPmat);
		shadowMVP1.mul(lightVmat);
		shadowMVP1.mul(mMat);

		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP1.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[10]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);
	
		gl.glDrawArrays(GL_TRIANGLES, 0, numCycel1Vertices);
      
      
      
      //////////////////////////////// cycle2 
      
      
      mMat.identity();
		mMat.translate(pyrLoc.x()+TRANSLATE+speed, pyrLoc.y(), pyrLoc.z()+TRANSLATE1+speed);
      mMat.rotateY((float)0.8);
      mMat.scale(0.2f,0.2f,0.2f);

      

		shadowMVP1.identity();
		shadowMVP1.mul(lightPmat);
		shadowMVP1.mul(lightVmat);
		shadowMVP1.mul(mMat);

		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP1.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[12]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);
	
		gl.glDrawArrays(GL_TRIANGLES, 0, numCycel2Vertices);
      
      
      //////////////////////////////// cycle3 
      

      mMat.identity();
		mMat.translate(pyrLoc.x()+TRANSLATE+speed, pyrLoc.y(), pyrLoc.z()+TRANSLATE1+speed);
      mMat.rotateY((float)0.8);
      
      mMat.scale(0.2f,0.2f,0.2f);
      mMat.translate(0.0f,1.78f,-2.7f);
      mMat.rotateX((float)ROTATE);
      mMat.translate(0.0f,-1.78f,2.7f);


		shadowMVP1.identity();
		shadowMVP1.mul(lightPmat);
		shadowMVP1.mul(lightVmat);
		shadowMVP1.mul(mMat);

		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP1.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[14]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);
	
		gl.glDrawArrays(GL_TRIANGLES, 0, numCycel3Vertices);
      
      
      //////////////////////////////// cycle4 
      

      
      mMat.identity();
		mMat.translate(pyrLoc.x()+TRANSLATE+speed, pyrLoc.y(), pyrLoc.z()+TRANSLATE1+speed);
      mMat.rotateY((float)0.8);
      mMat.scale(0.2f,0.2f,0.2f);
      mMat.translate(0.0f,1.78f,3.05f);
      mMat.rotateX((float)ROTATE);
      mMat.translate(0.0f,-1.78f,-3.05f);


		shadowMVP1.identity();
		shadowMVP1.mul(lightPmat);
		shadowMVP1.mul(lightVmat);
		shadowMVP1.mul(mMat);

		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP1.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[16]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);
	
		gl.glDrawArrays(GL_TRIANGLES, 0, numCycel4Vertices);
      
      
      ////////////////////////////////////////////////////////////////
      
      
	}
//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	public void passTwo()
	{	GL4 gl = (GL4) GLContext.getCurrentGL();
	
		gl.glUseProgram(renderingProgram2);
		
		mLoc = gl.glGetUniformLocation(renderingProgram2, "m_matrix");
		vLoc = gl.glGetUniformLocation(renderingProgram2, "v_matrix");
		pLoc = gl.glGetUniformLocation(renderingProgram2, "p_matrix");
		nLoc = gl.glGetUniformLocation(renderingProgram2, "norm_matrix");
		sLoc = gl.glGetUniformLocation(renderingProgram2, "shadowMVP");

		// draw the torus
			
		thisAmb = BmatAmb; // the torus is bronze
		thisDif = BmatDif;
		thisSpe = BmatSpe;
		thisShi = BmatShi;
		
		vMat.identity().rotateX((float)X_AXIS+0.3f).rotateY((float)Y_AXIS).setTranslation(-cameraLoc.x()+0.5f, -cameraLoc.y(), -cameraLoc.z()+ZOOM_IN+ZOOM_OUT+2.0f);
		currentLightPos.set(lightLoc);
		installLights(renderingProgram2);

		mMat.identity();
		mMat.translate(torusLoc.x(), torusLoc.y(), torusLoc.z());
		// mMat.rotateX((float)Math.toRadians(25.0f));
         
		
		mMat.invert(invTrMat);
		invTrMat.transpose(invTrMat);
		
		shadowMVP2.identity();
		shadowMVP2.mul(b);
		shadowMVP2.mul(lightPmat);
		shadowMVP2.mul(lightVmat);
		shadowMVP2.mul(mMat);
		
		gl.glUniformMatrix4fv(mLoc, 1, false, mMat.get(vals));
		gl.glUniformMatrix4fv(vLoc, 1, false, vMat.get(vals));
		gl.glUniformMatrix4fv(pLoc, 1, false, pMat.get(vals));
		gl.glUniformMatrix4fv(nLoc, 1, false, invTrMat.get(vals));
		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP2.get(vals));

// 		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[0]);
// 		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
// 		gl.glEnableVertexAttribArray(0);
// 
// 		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[2]);
// 		gl.glVertexAttribPointer(1, 3, GL_FLOAT, false, 0, 0);
// 		gl.glEnableVertexAttribArray(1);	
	
		gl.glClear(GL_DEPTH_BUFFER_BIT);
		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);
	
// 		gl.glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, vbo[4]);
// 		gl.glDrawElements(GL_TRIANGLES, numTorusIndices, GL_UNSIGNED_INT, 0);

		// draw the knight
		
		thisAmb = GmatAmb; 
		thisDif = GmatDif;
		thisSpe = GmatSpe;
		thisShi = GmatShi;
		
		mMat.identity();
//       mMat.translate((float)Math.sin(knight1), (float)Math.sin(knight2), knight3);
mMat.translate(knightX , knightY , knightZ );
      mMat.scale(0.1f,0.1f,0.1f);
		
		currentLightPos.set(lightLoc);
		installLights(renderingProgram2);

		shadowMVP2.identity();
		shadowMVP2.mul(b);
		shadowMVP2.mul(lightPmat);
		shadowMVP2.mul(lightVmat);
		shadowMVP2.mul(mMat);
		
		mMat.invert(invTrMat);
		invTrMat.transpose(invTrMat);

		gl.glUniformMatrix4fv(mLoc, 1, false, mMat.get(vals));
		gl.glUniformMatrix4fv(vLoc, 1, false, vMat.get(vals));
		gl.glUniformMatrix4fv(pLoc, 1, false, pMat.get(vals));
		gl.glUniformMatrix4fv(nLoc, 1, false, invTrMat.get(vals));
		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP2.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[1]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[3]);
		gl.glVertexAttribPointer(1, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(1);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);

		gl.glDrawArrays(GL_TRIANGLES, 0, numPyramidVertices);
      
      
      
      
      
      //rook
      
      mMat.identity();
		      mMat.translate(rookX, rookY, rookZ); // assuming rookY is static or 0

      mMat.scale(2.0f,2.0f,2.0f);
		currentLightPos.set(lightLoc);
		installLights(renderingProgram2);

		shadowMVP2.identity();
		shadowMVP2.mul(b);
		shadowMVP2.mul(lightPmat);
		shadowMVP2.mul(lightVmat);
		shadowMVP2.mul(mMat);
		
		mMat.invert(invTrMat);
		invTrMat.transpose(invTrMat);

		gl.glUniformMatrix4fv(mLoc, 1, false, mMat.get(vals));
		gl.glUniformMatrix4fv(vLoc, 1, false, vMat.get(vals));
		gl.glUniformMatrix4fv(pLoc, 1, false, pMat.get(vals));
		gl.glUniformMatrix4fv(nLoc, 1, false, invTrMat.get(vals));
		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP2.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[18]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[19]);
		gl.glVertexAttribPointer(1, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(1);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);

		gl.glDrawArrays(GL_TRIANGLES, 0, RookNumVert);
      
      
      
      
      //Board
      
      thisAmb = GmatAmb; 
		thisDif = GmatDif;
		thisSpe = GmatSpe;
		thisShi = GmatShi;
		
		mMat.identity();
		mMat.translate(pyrLoc.x(), pyrLoc.y()+0.0f, pyrLoc.z());
      mMat.scale(4.0f,1.0f,4.0f);
		
		currentLightPos.set(lightLoc);
		installLights(renderingProgram2);

		shadowMVP2.identity();
		shadowMVP2.mul(b);
		shadowMVP2.mul(lightPmat);
		shadowMVP2.mul(lightVmat);
		shadowMVP2.mul(mMat);
		
		mMat.invert(invTrMat);
		invTrMat.transpose(invTrMat);

		gl.glUniformMatrix4fv(mLoc, 1, false, mMat.get(vals));
		gl.glUniformMatrix4fv(vLoc, 1, false, vMat.get(vals));
		gl.glUniformMatrix4fv(pLoc, 1, false, pMat.get(vals));
		gl.glUniformMatrix4fv(nLoc, 1, false, invTrMat.get(vals));
		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP2.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[5]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[6]);
		gl.glVertexAttribPointer(1, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(1);
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[7]);
		gl.glVertexAttribPointer(2, 2, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(2);

		gl.glActiveTexture(GL_TEXTURE1);
		gl.glBindTexture(GL_TEXTURE_2D, BoardTexture);
      
      gl.glDisable(GL_CULL_FACE);
 
 		// gl.glEnable(GL_CULL_FACE);
 		// gl.glFrontFace(GL_CCW);
 		gl.glEnable(GL_DEPTH_TEST);
 		gl.glDepthFunc(GL_LEQUAL);
      
      // System.out.println(Board.getNumVertices());

		gl.glDrawArrays(GL_TRIANGLES, 0, Board.getNumVertices());
      
      
      
      ////////////////////////////////////////////cycle
      
      ///////////////////////////////////////////body
      thisAmb = GmatAmb; 
		thisDif = GmatDif;
		thisSpe = GmatSpe;
		thisShi = GmatShi;
		
		mMat.identity();
		mMat.translate(pyrLoc.x()+TRANSLATE+speed, pyrLoc.y(), pyrLoc.z()+TRANSLATE1+speed);
      mMat.rotateY((float)0.8);
      mMat.scale(0.2f,0.2f,0.2f);
		

		currentLightPos.set(lightLoc);
      installLights(renderingProgram2);

		shadowMVP2.identity();
		shadowMVP2.mul(b);
		shadowMVP2.mul(lightPmat);
		shadowMVP2.mul(lightVmat);
		shadowMVP2.mul(mMat);
		
		mMat.invert(invTrMat);
		invTrMat.transpose(invTrMat);

		gl.glUniformMatrix4fv(mLoc, 1, false, mMat.get(vals));
		gl.glUniformMatrix4fv(vLoc, 1, false, vMat.get(vals));
		gl.glUniformMatrix4fv(pLoc, 1, false, pMat.get(vals));
		gl.glUniformMatrix4fv(nLoc, 1, false, invTrMat.get(vals));
		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP2.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[10]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[11]);
		gl.glVertexAttribPointer(1, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(1);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);

		gl.glDrawArrays(GL_TRIANGLES, 0, numCycel1Vertices);
      
      
      
      ///////////////////////////////////////////back_wheel
 
		
      
      mMat.identity();
		mMat.translate(pyrLoc.x()+TRANSLATE+speed, pyrLoc.y(), pyrLoc.z()+TRANSLATE1+speed);
      mMat.rotateY((float)0.8);
      mMat.scale(0.2f,0.2f,0.2f);

      

		currentLightPos.set(lightLoc);
      installLights(renderingProgram2);

		shadowMVP2.identity();
		shadowMVP2.mul(b);
		shadowMVP2.mul(lightPmat);
		shadowMVP2.mul(lightVmat);
		shadowMVP2.mul(mMat);
		
		mMat.invert(invTrMat);
		invTrMat.transpose(invTrMat);

		gl.glUniformMatrix4fv(mLoc, 1, false, mMat.get(vals));
		gl.glUniformMatrix4fv(vLoc, 1, false, vMat.get(vals));
		gl.glUniformMatrix4fv(pLoc, 1, false, pMat.get(vals));
		gl.glUniformMatrix4fv(nLoc, 1, false, invTrMat.get(vals));
		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP2.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[12]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[13]);
		gl.glVertexAttribPointer(1, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(1);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);

		gl.glDrawArrays(GL_TRIANGLES, 0, numCycel2Vertices);
      
      
      ///////////////////////////////////////////front_wheel

		
      mMat.identity();
		mMat.translate(pyrLoc.x()+TRANSLATE+speed, pyrLoc.y(), pyrLoc.z()+TRANSLATE1+speed);
      mMat.rotateY((float)0.8);
      
      mMat.scale(0.2f,0.2f,0.2f);
      mMat.translate(0.0f,1.78f,-2.7f);
      mMat.rotateX((float)ROTATE);
      mMat.translate(0.0f,-1.78f,2.7f);

      
      

		currentLightPos.set(lightLoc);
      installLights(renderingProgram2);

		shadowMVP2.identity();
		shadowMVP2.mul(b);
		shadowMVP2.mul(lightPmat);
		shadowMVP2.mul(lightVmat);
		shadowMVP2.mul(mMat);
		
		mMat.invert(invTrMat);
		invTrMat.transpose(invTrMat);

		gl.glUniformMatrix4fv(mLoc, 1, false, mMat.get(vals));
		gl.glUniformMatrix4fv(vLoc, 1, false, vMat.get(vals));
		gl.glUniformMatrix4fv(pLoc, 1, false, pMat.get(vals));
		gl.glUniformMatrix4fv(nLoc, 1, false, invTrMat.get(vals));
		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP2.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[14]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[15]);
		gl.glVertexAttribPointer(1, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(1);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);

		gl.glDrawArrays(GL_TRIANGLES, 0, numCycel3Vertices);
      
      
      
      ///////////////////////////////////////////steering

		
      
      mMat.identity();
		mMat.translate(pyrLoc.x()+TRANSLATE+speed, pyrLoc.y(), pyrLoc.z()+TRANSLATE1+speed);
      mMat.rotateY((float)0.8);
      mMat.scale(0.2f,0.2f,0.2f);
      mMat.translate(0.0f,1.78f,3.05f);
      mMat.rotateX((float)ROTATE);
      mMat.translate(0.0f,-1.78f,-3.05f);
      
      

		currentLightPos.set(lightLoc);
      installLights(renderingProgram2);

		shadowMVP2.identity();
		shadowMVP2.mul(b);
		shadowMVP2.mul(lightPmat);
		shadowMVP2.mul(lightVmat);
		shadowMVP2.mul(mMat);
		
		mMat.invert(invTrMat);
		invTrMat.transpose(invTrMat);

		gl.glUniformMatrix4fv(mLoc, 1, false, mMat.get(vals));
		gl.glUniformMatrix4fv(vLoc, 1, false, vMat.get(vals));
		gl.glUniformMatrix4fv(pLoc, 1, false, pMat.get(vals));
		gl.glUniformMatrix4fv(nLoc, 1, false, invTrMat.get(vals));
		gl.glUniformMatrix4fv(sLoc, 1, false, shadowMVP2.get(vals));
		
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[16]);
		gl.glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(0);

		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[17]);
		gl.glVertexAttribPointer(1, 3, GL_FLOAT, false, 0, 0);
		gl.glEnableVertexAttribArray(1);

		gl.glEnable(GL_CULL_FACE);
		gl.glFrontFace(GL_CCW);
		gl.glEnable(GL_DEPTH_TEST);
		gl.glDepthFunc(GL_LEQUAL);

		gl.glDrawArrays(GL_TRIANGLES, 0, numCycel4Vertices);


      
      
	}

	public void init(GLAutoDrawable drawable)
	{	GL4 gl = (GL4) GLContext.getCurrentGL();
		renderingProgram1 = Utils.createShaderProgram("code/vert1shader.glsl", "code/frag1shader.glsl");
		renderingProgram2 = Utils.createShaderProgram("code/vert2shader.glsl", "code/frag2shader.glsl");
      sky = Utils.createShaderProgram("code/SkyvertShader.glsl", "code/SkyfragShader.glsl");

		aspect = (float) myCanvas.getWidth() / (float) myCanvas.getHeight();
		pMat.identity().setPerspective((float) Math.toRadians(60.0f), aspect, 0.1f, 1000.0f);

		setupVertices();
		setupShadowBuffers();
      
       BoardTexture = Utils.loadTexture("BOARD1.jpg");
       skyboxTexture = Utils.loadTexture("lake.jpg");
				
		b.set(
			0.5f, 0.0f, 0.0f, 0.0f,
			0.0f, 0.5f, 0.0f, 0.0f,
			0.0f, 0.0f, 0.5f, 0.0f,
			0.5f, 0.5f, 0.5f, 1.0f);
	}
	
	private void setupShadowBuffers()
	{	GL4 gl = (GL4) GLContext.getCurrentGL();
		scSizeX = myCanvas.getWidth();
		scSizeY = myCanvas.getHeight();
	
		gl.glGenFramebuffers(1, shadowBuffer, 0);
	
		gl.glGenTextures(1, shadowTex, 0);
		gl.glBindTexture(GL_TEXTURE_2D, shadowTex[0]);
		gl.glTexImage2D(GL_TEXTURE_2D, 0, GL_DEPTH_COMPONENT32,
						scSizeX, scSizeY, 0, GL_DEPTH_COMPONENT, GL_FLOAT, null);
		gl.glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
		gl.glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
		gl.glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_COMPARE_MODE, GL_COMPARE_REF_TO_TEXTURE);
		gl.glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_COMPARE_FUNC, GL_LEQUAL);
		
		// may reduce shadow border artifacts
		gl.glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
		gl.glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
	}

	private void setupVertices()
	{	GL4 gl = (GL4) GLContext.getCurrentGL();
	
   
      //Skybox
      
      	float[] cubeVertexPositions =
		{	-1.0f,  1.0f, -1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f,
			1.0f, -1.0f, -1.0f, 1.0f,  1.0f, -1.0f, -1.0f,  1.0f, -1.0f,
			1.0f, -1.0f, -1.0f, 1.0f, -1.0f,  1.0f, 1.0f,  1.0f, -1.0f,
			1.0f, -1.0f,  1.0f, 1.0f,  1.0f,  1.0f, 1.0f,  1.0f, -1.0f,
			1.0f, -1.0f,  1.0f, -1.0f, -1.0f,  1.0f, 1.0f,  1.0f,  1.0f,
			-1.0f, -1.0f,  1.0f, -1.0f,  1.0f,  1.0f, 1.0f,  1.0f,  1.0f,
			-1.0f, -1.0f,  1.0f, -1.0f, -1.0f, -1.0f, -1.0f,  1.0f,  1.0f,
			-1.0f, -1.0f, -1.0f, -1.0f,  1.0f, -1.0f, -1.0f,  1.0f,  1.0f,
			-1.0f, -1.0f,  1.0f,  1.0f, -1.0f,  1.0f,  1.0f, -1.0f, -1.0f,
			1.0f, -1.0f, -1.0f, -1.0f, -1.0f, -1.0f, -1.0f, -1.0f,  1.0f,
			-1.0f,  1.0f, -1.0f, 1.0f,  1.0f, -1.0f, 1.0f,  1.0f,  1.0f,
			1.0f,  1.0f,  1.0f, -1.0f,  1.0f,  1.0f, -1.0f,  1.0f, -1.0f
		};
		
		float[] cubeTextureCoord =
		{	1.00f, 0.6666666f, 1.00f, 0.3333333f, 0.75f, 0.3333333f,	// back face lower right
			0.75f, 0.3333333f, 0.75f, 0.6666666f, 1.00f, 0.6666666f,	// back face upper left
			0.75f, 0.3333333f, 0.50f, 0.3333333f, 0.75f, 0.6666666f,	// right face lower right
			0.50f, 0.3333333f, 0.50f, 0.6666666f, 0.75f, 0.6666666f,	// right face upper left
			0.50f, 0.3333333f, 0.25f, 0.3333333f, 0.50f, 0.6666666f,	// front face lower right
			0.25f, 0.3333333f, 0.25f, 0.6666666f, 0.50f, 0.6666666f,	// front face upper left
			0.25f, 0.3333333f, 0.00f, 0.3333333f, 0.25f, 0.6666666f,	// left face lower right
			0.00f, 0.3333333f, 0.00f, 0.6666666f, 0.25f, 0.6666666f,	// left face upper left
			0.25f, 0.3333333f, 0.50f, 0.3333333f, 0.50f, 0.0000000f,	// bottom face upper right
			0.50f, 0.0000000f, 0.25f, 0.0000000f, 0.25f, 0.3333333f,	// bottom face lower left
			0.25f, 1.0000000f, 0.50f, 1.0000000f, 0.50f, 0.6666666f,	// top face upper right
			0.50f, 0.6666666f, 0.25f, 0.6666666f, 0.25f, 1.0000000f		// top face lower left
		};

      
      
   
   
   
		// knight definition
		ImportedModel pyramid = new ImportedModel("OBJ1.obj");
		numPyramidVertices = pyramid.getNumVertices();
		Vector3f[] vertices = pyramid.getVertices();
		Vector3f[] normals = pyramid.getNormals();
		
		float[] pyramidPvalues = new float[numPyramidVertices*3];
		float[] pyramidNvalues = new float[numPyramidVertices*3];
		
		for (int i=0; i<numPyramidVertices; i++)
		{	pyramidPvalues[i*3]   = (float) (vertices[i]).x();
			pyramidPvalues[i*3+1] = (float) (vertices[i]).y();
			pyramidPvalues[i*3+2] = (float) (vertices[i]).z();
			pyramidNvalues[i*3]   = (float) (normals[i]).x();
			pyramidNvalues[i*3+1] = (float) (normals[i]).y();
			pyramidNvalues[i*3+2] = (float) (normals[i]).z();
		}

      
      //rook
      ImportedModel Rook = new ImportedModel("Rook.obj");
		RookNumVert = Rook.getNumVertices();
		Vector3f[] Rvertices = Rook.getVertices();
		Vector3f[] Rnormals = Rook.getNormals();
		
		float[] rookPvalues = new float[RookNumVert*3];
		float[] rookNvalues = new float[RookNumVert*3];
		
		for (int i=0; i<RookNumVert; i++)
		{	rookPvalues[i*3]   = (float) (Rvertices[i]).x();
			rookPvalues[i*3+1] = (float) (Rvertices[i]).y();
			rookPvalues[i*3+2] = (float) (Rvertices[i]).z();
			rookNvalues[i*3]   = (float) (Rnormals[i]).x();
			rookNvalues[i*3+1] = (float) (Rnormals[i]).y();
			rookNvalues[i*3+2] = (float) (Rnormals[i]).z();
		}


      // board defination
      Board = new ImportedModel("CHESS.obj");
	   numBoardVertices = Board.getNumVertices();
		Vector3f[] Boardvertices = Board.getVertices();
      Vector2f[] Boardtexs = Board.getTexCoords();
		Vector3f[] Boardnormals = Board.getNormals();
		
		float[] BoardPvalues = new float[numBoardVertices*3];
      float[] BoardTvalues = new float[numBoardVertices*2];
		float[] BoardNvalues = new float[numBoardVertices*3];
		
		for (int i=0; i<numBoardVertices; i++)
		{	BoardPvalues[i*3]   = (float) (Boardvertices[i]).x();
			BoardPvalues[i*3+1] = (float) (Boardvertices[i]).y();
			BoardPvalues[i*3+2] = (float) (Boardvertices[i]).z();
         BoardTvalues[i*2]   = (float) (Boardtexs[i]).x();
			BoardTvalues[i*2+1] = (float) (Boardtexs[i]).y();
			BoardNvalues[i*3]   = (float) (Boardnormals[i]).x();
			BoardNvalues[i*3+1] = (float) (Boardnormals[i]).y();
			BoardNvalues[i*3+2] = (float) (Boardnormals[i]).z();
		}
      


 /////////////////////////////////////// cycle defination1
      
      ImportedModel cycle1 = new ImportedModel("body_2.obj");
		numCycel1Vertices = cycle1.getNumVertices();
		Vector3f[] cycle1vertices = cycle1.getVertices();
		Vector3f[] cycle1normals = cycle1.getNormals();
		
		float[] cycle1Pvalues = new float[numCycel1Vertices*3];
		float[] cycle1Nvalues = new float[numCycel1Vertices*3];
		
		for (int i=0; i<numCycel1Vertices; i++)
		{	cycle1Pvalues[i*3]   = (float) (cycle1vertices[i]).x();
			cycle1Pvalues[i*3+1] = (float) (cycle1vertices[i]).y();
			cycle1Pvalues[i*3+2] = (float) (cycle1vertices[i]).z();
			cycle1Nvalues[i*3]   = (float) (cycle1normals[i]).x();
			cycle1Nvalues[i*3+1] = (float) (cycle1normals[i]).y();
			cycle1Nvalues[i*3+2] = (float) (cycle1normals[i]).z();
		}
      
      
      /////////////////////////////////////// cycle defination2
      
      ImportedModel cycle2 = new ImportedModel("steering_1.obj");
		numCycel2Vertices = cycle2.getNumVertices();
		Vector3f[] cycle2vertices = cycle2.getVertices();
		Vector3f[] cycle2normals = cycle2.getNormals();
		
		float[] cycle2Pvalues = new float[numCycel2Vertices*3];
		float[] cycle2Nvalues = new float[numCycel2Vertices*3];
		
		for (int i=0; i<numCycel2Vertices; i++)
		{	cycle2Pvalues[i*3]   = (float) (cycle2vertices[i]).x();
			cycle2Pvalues[i*3+1] = (float) (cycle2vertices[i]).y();
			cycle2Pvalues[i*3+2] = (float) (cycle2vertices[i]).z();
			cycle2Nvalues[i*3]   = (float) (cycle2normals[i]).x();
			cycle2Nvalues[i*3+1] = (float) (cycle2normals[i]).y();
			cycle2Nvalues[i*3+2] = (float) (cycle2normals[i]).z();
		}
      
      
      /////////////////////////////////////// cycle defination3
      
      ImportedModel cycle3 = new ImportedModel("back_wheel_1.obj");
		numCycel3Vertices = cycle3.getNumVertices();
		Vector3f[] cycle3vertices = cycle3.getVertices();
		Vector3f[] cycle3normals = cycle3.getNormals();
		
		float[] cycle3Pvalues = new float[numCycel3Vertices*3];
		float[] cycle3Nvalues = new float[numCycel3Vertices*3];
		
		for (int i=0; i<numCycel3Vertices; i++)
		{	cycle3Pvalues[i*3]   = (float) (cycle3vertices[i]).x();
			cycle3Pvalues[i*3+1] = (float) (cycle3vertices[i]).y();
			cycle3Pvalues[i*3+2] = (float) (cycle3vertices[i]).z();
			cycle3Nvalues[i*3]   = (float) (cycle3normals[i]).x();
			cycle3Nvalues[i*3+1] = (float) (cycle3normals[i]).y();
			cycle3Nvalues[i*3+2] = (float) (cycle3normals[i]).z();
		}
      
      /////////////////////////////////////// cycle defination4
      
      ImportedModel cycle4 = new ImportedModel("front_wheel_1.obj");
		numCycel4Vertices = cycle4.getNumVertices();
		Vector3f[] cycle4vertices = cycle4.getVertices();
		Vector3f[] cycle4normals = cycle4.getNormals();
		
		float[] cycle4Pvalues = new float[numCycel4Vertices*3];
		float[] cycle4Nvalues = new float[numCycel4Vertices*3];
		
		for (int i=0; i<numCycel4Vertices; i++)
		{	cycle4Pvalues[i*3]   = (float) (cycle4vertices[i]).x();
			cycle4Pvalues[i*3+1] = (float) (cycle4vertices[i]).y();
			cycle4Pvalues[i*3+2] = (float) (cycle4vertices[i]).z();
			cycle4Nvalues[i*3]   = (float) (cycle4normals[i]).x();
			cycle4Nvalues[i*3+1] = (float) (cycle4normals[i]).y();
			cycle4Nvalues[i*3+2] = (float) (cycle4normals[i]).z();
		}



		// torus definition
		myTorus = new Torus(0.6f, 0.4f, 48);
		numTorusVertices = myTorus.getNumVertices();
		numTorusIndices = myTorus.getNumIndices();
		vertices = myTorus.getVertices();
		normals = myTorus.getNormals();
		int[] indices = myTorus.getIndices();
		
		float[] torusPvalues = new float[vertices.length*3];
		float[] torusNvalues = new float[normals.length*3];

		for (int i=0; i<numTorusVertices; i++)
		{	torusPvalues[i*3]   = (float) vertices[i].x();
			torusPvalues[i*3+1] = (float) vertices[i].y();
			torusPvalues[i*3+2] = (float) vertices[i].z();
			torusNvalues[i*3]   = (float) normals[i].x();
			torusNvalues[i*3+1] = (float) normals[i].y();
			torusNvalues[i*3+2] = (float) normals[i].z();
		}

		// buffers definition
		gl.glGenVertexArrays(vao.length, vao, 0);
		gl.glBindVertexArray(vao[0]);

		gl.glGenBuffers(25, vbo, 0);

		//  put the Torus vertices into the first buffer,
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[0]);
		FloatBuffer vertBuf = Buffers.newDirectFloatBuffer(torusPvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, vertBuf.limit()*4, vertBuf, GL_STATIC_DRAW);
		
		//  load the pyramid vertices into the second buffer
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[1]);
		FloatBuffer pyrVertBuf = Buffers.newDirectFloatBuffer(pyramidPvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, pyrVertBuf.limit()*4, pyrVertBuf, GL_STATIC_DRAW);
		
		// load the torus normal coordinates into the third buffer
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[2]);
		FloatBuffer torusNorBuf = Buffers.newDirectFloatBuffer(torusNvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, torusNorBuf.limit()*4, torusNorBuf, GL_STATIC_DRAW);
		
		// load the pyramid normal coordinates into the fourth buffer
		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[3]);
		FloatBuffer pyrNorBuf = Buffers.newDirectFloatBuffer(pyramidNvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, pyrNorBuf.limit()*4, pyrNorBuf, GL_STATIC_DRAW);
		
		gl.glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, vbo[4]);
		IntBuffer idxBuf = Buffers.newDirectIntBuffer(indices);
		gl.glBufferData(GL_ELEMENT_ARRAY_BUFFER, idxBuf.limit()*4, idxBuf, GL_STATIC_DRAW);
      
      
      ////
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[5]);
		FloatBuffer BoardVertBuf = Buffers.newDirectFloatBuffer(BoardPvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, BoardVertBuf.limit()*4, BoardVertBuf, GL_STATIC_DRAW);
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[6]);
		FloatBuffer BoardNorBuf = Buffers.newDirectFloatBuffer(BoardNvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, BoardNorBuf.limit()*4,BoardNorBuf, GL_STATIC_DRAW);
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[7]);
		FloatBuffer BoardTex = Buffers.newDirectFloatBuffer(BoardTvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, BoardTex.limit()*4, BoardTex, GL_STATIC_DRAW);
      
      
      ////
      
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[8]);
		FloatBuffer cvertBuf = Buffers.newDirectFloatBuffer(cubeVertexPositions);
		gl.glBufferData(GL_ARRAY_BUFFER, cvertBuf.limit()*4, cvertBuf, GL_STATIC_DRAW);

		gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[9]);
		FloatBuffer ctexBuf = Buffers.newDirectFloatBuffer(cubeTextureCoord);
		gl.glBufferData(GL_ARRAY_BUFFER, ctexBuf.limit()*4, ctexBuf, GL_STATIC_DRAW);
      
     
      ////
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[10]);
		FloatBuffer cyc1VertBuf = Buffers.newDirectFloatBuffer(cycle1Pvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, cyc1VertBuf.limit()*4, cyc1VertBuf, GL_STATIC_DRAW);
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[11]);
		FloatBuffer cyc1NorBuf = Buffers.newDirectFloatBuffer(cycle1Nvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, cyc1NorBuf.limit()*4, cyc1NorBuf, GL_STATIC_DRAW);
      
      ////
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[12]);
		FloatBuffer cyc2VertBuf = Buffers.newDirectFloatBuffer(cycle2Pvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, cyc2VertBuf.limit()*4, cyc2VertBuf, GL_STATIC_DRAW);
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[13]);
		FloatBuffer cyc2NorBuf = Buffers.newDirectFloatBuffer(cycle2Nvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, cyc2NorBuf.limit()*4, cyc2NorBuf, GL_STATIC_DRAW);
      
      ////
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[14]);
		FloatBuffer cyc3VertBuf = Buffers.newDirectFloatBuffer(cycle3Pvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, cyc3VertBuf.limit()*4, cyc3VertBuf, GL_STATIC_DRAW);
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[15]);
		FloatBuffer cyc3NorBuf = Buffers.newDirectFloatBuffer(cycle3Nvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, cyc3NorBuf.limit()*4, cyc3NorBuf, GL_STATIC_DRAW);
      
      ////
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[16]);
		FloatBuffer cyc4VertBuf = Buffers.newDirectFloatBuffer(cycle4Pvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, cyc4VertBuf.limit()*4, cyc4VertBuf, GL_STATIC_DRAW);
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[17]);
		FloatBuffer cyc4NorBuf = Buffers.newDirectFloatBuffer(cycle4Nvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, cyc4NorBuf.limit()*4, cyc4NorBuf, GL_STATIC_DRAW);
      
      ////
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[18]);
		FloatBuffer rookVertBuf = Buffers.newDirectFloatBuffer(rookPvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, rookVertBuf.limit()*4, rookVertBuf, GL_STATIC_DRAW);
      
      gl.glBindBuffer(GL_ARRAY_BUFFER, vbo[19]);
		FloatBuffer rookNorBuf = Buffers.newDirectFloatBuffer(rookNvalues);
		gl.glBufferData(GL_ARRAY_BUFFER, rookNorBuf.limit()*4, rookNorBuf, GL_STATIC_DRAW);

      
	}
	
	private void installLights(int renderingProgram)
	{	GL4 gl = (GL4) GLContext.getCurrentGL();

		lightPos[0]=currentLightPos.x(); lightPos[1]=currentLightPos.y(); lightPos[2]=currentLightPos.z();
		
		// set current material values
		matAmb = thisAmb;
		matDif = thisDif;
		matSpe = thisSpe;
		matShi = thisShi;
		
		// get the locations of the light and material fields in the shader
		globalAmbLoc = gl.glGetUniformLocation(renderingProgram, "globalAmbient");
		ambLoc = gl.glGetUniformLocation(renderingProgram, "light.ambient");
		diffLoc = gl.glGetUniformLocation(renderingProgram, "light.diffuse");
		specLoc = gl.glGetUniformLocation(renderingProgram, "light.specular");
		posLoc = gl.glGetUniformLocation(renderingProgram, "light.position");
		mambLoc = gl.glGetUniformLocation(renderingProgram, "material.ambient");
		mdiffLoc = gl.glGetUniformLocation(renderingProgram, "material.diffuse");
		mspecLoc = gl.glGetUniformLocation(renderingProgram, "material.specular");
		mshiLoc = gl.glGetUniformLocation(renderingProgram, "material.shininess");
	
		//  set the uniform light and material values in the shader
		gl.glProgramUniform4fv(renderingProgram, globalAmbLoc, 1, globalAmbient, 0);
		gl.glProgramUniform4fv(renderingProgram, ambLoc, 1, lightAmbient, 0);
		gl.glProgramUniform4fv(renderingProgram, diffLoc, 1, lightDiffuse, 0);
		gl.glProgramUniform4fv(renderingProgram, specLoc, 1, lightSpecular, 0);
		gl.glProgramUniform3fv(renderingProgram, posLoc, 1, lightPos, 0);
		gl.glProgramUniform4fv(renderingProgram, mambLoc, 1, matAmb, 0);
		gl.glProgramUniform4fv(renderingProgram, mdiffLoc, 1, matDif, 0);
		gl.glProgramUniform4fv(renderingProgram, mspecLoc, 1, matSpe, 0);
		gl.glProgramUniform1f(renderingProgram, mshiLoc, matShi);
	}

	public static void main(String[] args) { new Code(); }
	public void dispose(GLAutoDrawable drawable) {}

	public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height)
	{	GL4 gl = (GL4) GLContext.getCurrentGL();

		aspect = (float) myCanvas.getWidth() / (float) myCanvas.getHeight();
		pMat.identity().setPerspective((float) Math.toRadians(60.0f), aspect, 0.1f, 1000.0f);

		setupShadowBuffers();
	}
}