package com.bYonath.main.entities;

import com.bYonath.main.utils.Box2DUtils;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

public class Player
{
    private Body playerBody;

    public Player(World world)
    {
        playerBody = Box2DUtils.CreateBox(world, false, true, 32,32,10,10);

    }

    public void update()
    {
        Vector2 velocity = new Vector2(0,0);

        // Basic movement keys (will add a stopping area)
        if(Gdx.input.isKeyPressed(Input.Keys.A))
        {
            velocity.x = -5;
        }
        if(Gdx.input.isKeyPressed(Input.Keys.D))
        {
            velocity.x = 5;
        }
        if(Gdx.input.isKeyPressed(Input.Keys.W))
        {
            velocity.y = 5;
        }
        if(Gdx.input.isKeyPressed(Input.Keys.S))
        {
            velocity.y = -5;
        }

        System.out.println(velocity.x + " " + velocity.y);

        // Bullet Key (as in mouse press)
        if(Gdx.input.isTouched())
        {
            System.out.println("Bullet Fired");
        }

        playerBody.setLinearVelocity(velocity.x,velocity.y);

    }

}
