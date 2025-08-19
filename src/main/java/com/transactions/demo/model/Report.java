package com.transactions.demo.model;

import java.util.List;

// report object
public class Report {
    private List<ReportItem> failedRecords;

    public Report(List<ReportItem> failedRecords){
        this.failedRecords= failedRecords;
    }

    public List<ReportItem> getFailedRecords(){
        return failedRecords;
    }

}
