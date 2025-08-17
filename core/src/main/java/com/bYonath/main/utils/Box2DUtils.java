package com.bYonath.main.utils;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

public class Box2DUtils
{

    // Box2D Constants
    public static final float PPM = 32f;
    public static final float SCALE = 2f;

    public static Body
    CreateBox
        (World world, boolean isStatic, boolean isFixed,
         int width, int height, int x, int y)
    {

        Body body;

        BodyDef bodyDef = new BodyDef();

        if(isStatic) bodyDef.type = BodyDef.BodyType.StaticBody;
        else bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.x = x/PPM;
        bodyDef.position.y = y/PPM;


        body = world.createBody(bodyDef);

        PolygonShape shape = new PolygonShape();

        shape.setAsBox(width/SCALE/PPM, height/SCALE/PPM);

        body.createFixture(shape, 1.0f);

        return body;

    }

}
