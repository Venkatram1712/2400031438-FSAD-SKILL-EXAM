package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="restaurant")
public class Restaurant
{
    @Id
    private int rid;   // Restaurant ID (manual entry)

    private String name;
    private String date;
    private String status;

    public Restaurant()
    {
        
    }

    public int getRid() 
    {
        return rid;
    }

    public void setRid(int rid) 
    {
        this.rid = rid;
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getDate() 
    {
        return date;
    }

    public void setDate(String date) 
    {
        this.date = date;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }
}