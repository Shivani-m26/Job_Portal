package com.example.shivani.jobApp.Service;


import com.example.shivani.jobApp.Model.JobPost;
import com.example.shivani.jobApp.Repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class JobService {

    @Autowired
    private JobRepo repo;



    public void addJob(JobPost jobPost){
        repo.addJob(jobPost);

    }

    public List<JobPost> getAllJobs(){
        return repo.getAllJobs();



    }



}
