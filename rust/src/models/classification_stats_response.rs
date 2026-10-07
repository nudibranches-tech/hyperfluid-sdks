// this file is @generated
use serde::{Deserialize, Serialize};

/// Response for classification statistics.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ClassificationStatsResponse {
    pub ai_classified_count: i64,

    pub classified_count: i64,

    pub confidential_count: i64,

    pub financial_count: i64,

    pub internal_count: i64,

    pub legal_count: i64,

    pub manual_classified_count: i64,

    pub pci_count: i64,

    pub phi_count: i64,

    pub pii_count: i64,

    pub public_count: i64,

    pub restricted_count: i64,

    pub total_tables: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ClassificationStatsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ai_classified_count: i64,
        classified_count: i64,
        confidential_count: i64,
        financial_count: i64,
        internal_count: i64,
        legal_count: i64,
        manual_classified_count: i64,
        pci_count: i64,
        phi_count: i64,
        pii_count: i64,
        public_count: i64,
        restricted_count: i64,
        total_tables: i64,
    ) -> Self {
        Self {
            ai_classified_count,
            classified_count,
            confidential_count,
            financial_count,
            internal_count,
            legal_count,
            manual_classified_count,
            pci_count,
            phi_count,
            pii_count,
            public_count,
            restricted_count,
            total_tables,
            extra: serde_json::Map::new(),
        }
    }
}
