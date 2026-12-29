// this file is @generated

/// Audit payload for an export of the vulnerabilities of an organization's workloads.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkloadVulnerabilitiesExportedLog {
    /// `json`, `csv` or `markdown`.
    pub format: String,

    /// The exported environment; absent when the export covers all of them.
    pub harbor_id: Option<uuid::Uuid>,

    /// How many vulnerabilities it carried.
    pub vulnerabilities: i32,

    /// How many workloads the export covered.
    pub workloads: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkloadVulnerabilitiesExportedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(format: impl Into<String>, vulnerabilities: i32, workloads: i32) -> Self {
        Self {
            format: format.into(),
            harbor_id: None,
            vulnerabilities,
            workloads,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkloadVulnerabilitiesExportedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("format")?;
        let field_1 = fields.optional("harbor_id")?;
        let field_2 = fields.required("vulnerabilities")?;
        let field_3 = fields.required("workloads")?;
        let rest = fields.rest()?;
        Ok(Self {
            format: field_0,
            harbor_id: field_1,
            vulnerabilities: field_2,
            workloads: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkloadVulnerabilitiesExportedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("format", &self.format)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("vulnerabilities", &self.vulnerabilities)?;
        out.put("workloads", &self.workloads)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkloadVulnerabilitiesExportedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkloadVulnerabilitiesExportedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
