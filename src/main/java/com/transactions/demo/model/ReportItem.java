package com.transactions.demo.model;

import lombok.Data;

// failed record POJO for report
@Data
public class ReportItem {

        private Long reference;
        private String description;
        public ReportItem(Long ref, String desc) {
            this.reference = ref;
            this.description = desc;
        }
}
