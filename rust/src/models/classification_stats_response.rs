// this file is @generated

/// Response for classification statistics.
#[derive(Clone, Debug, PartialEq)]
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

impl crate::models::codec::Decode for ClassificationStatsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("ai_classified_count")?;
        let field_1 = fields.required("classified_count")?;
        let field_2 = fields.required("confidential_count")?;
        let field_3 = fields.required("financial_count")?;
        let field_4 = fields.required("internal_count")?;
        let field_5 = fields.required("legal_count")?;
        let field_6 = fields.required("manual_classified_count")?;
        let field_7 = fields.required("pci_count")?;
        let field_8 = fields.required("phi_count")?;
        let field_9 = fields.required("pii_count")?;
        let field_10 = fields.required("public_count")?;
        let field_11 = fields.required("restricted_count")?;
        let field_12 = fields.required("total_tables")?;
        let rest = fields.rest()?;
        Ok(Self {
            ai_classified_count: field_0,
            classified_count: field_1,
            confidential_count: field_2,
            financial_count: field_3,
            internal_count: field_4,
            legal_count: field_5,
            manual_classified_count: field_6,
            pci_count: field_7,
            phi_count: field_8,
            pii_count: field_9,
            public_count: field_10,
            restricted_count: field_11,
            total_tables: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ClassificationStatsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("ai_classified_count", &self.ai_classified_count)?;
        out.put("classified_count", &self.classified_count)?;
        out.put("confidential_count", &self.confidential_count)?;
        out.put("financial_count", &self.financial_count)?;
        out.put("internal_count", &self.internal_count)?;
        out.put("legal_count", &self.legal_count)?;
        out.put("manual_classified_count", &self.manual_classified_count)?;
        out.put("pci_count", &self.pci_count)?;
        out.put("phi_count", &self.phi_count)?;
        out.put("pii_count", &self.pii_count)?;
        out.put("public_count", &self.public_count)?;
        out.put("restricted_count", &self.restricted_count)?;
        out.put("total_tables", &self.total_tables)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ClassificationStatsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ClassificationStatsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
