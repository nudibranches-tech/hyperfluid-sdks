// this file is @generated
use super::{
    table_health_finding_kind::TableHealthFindingKind, table_health_severity::TableHealthSeverity,
};

/// One reason a table is not healthy.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TableHealthFinding {
    pub kind: TableHealthFindingKind,

    /// The measured value. Its unit depends on `kind`; see the variant docs.
    pub observed: f64,

    /// The maintenance operation that fixes it — `compact_files`,
    /// `expire_snapshots`.
    pub remedy: String,

    pub severity: TableHealthSeverity,

    /// The value `observed` had to cross for this finding to fire, on the same
    /// scale. Returned so the UI can say what the verdict was measured against
    /// instead of asking the reader to trust it.
    pub threshold: f64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TableHealthFinding {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        kind: impl Into<TableHealthFindingKind>,
        observed: f64,
        remedy: impl Into<String>,
        severity: impl Into<TableHealthSeverity>,
        threshold: f64,
    ) -> Self {
        Self {
            kind: kind.into(),
            observed,
            remedy: remedy.into(),
            severity: severity.into(),
            threshold,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TableHealthFinding {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("observed")?;
        let field_2 = fields.required("remedy")?;
        let field_3 = fields.required("severity")?;
        let field_4 = fields.required("threshold")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            observed: field_1,
            remedy: field_2,
            severity: field_3,
            threshold: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TableHealthFinding {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("observed", &self.observed)?;
        out.put("remedy", &self.remedy)?;
        out.put("severity", &self.severity)?;
        out.put("threshold", &self.threshold)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TableHealthFinding {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TableHealthFinding {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
