// this file is @generated

/// Live state of a table or a schema declared on the platform.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CrdStatusSnapshot {
    /// Columns present in Trino but not declared in the spec. They are never dropped automatically.
    /// Empty for schemas.
    pub extra_columns: Option<Vec<String>>,

    pub message: Option<String>,

    /// Columns declared in the spec but absent from the Trino table. Empty for schemas.
    pub missing_columns: Option<Vec<String>>,

    /// `Pending` / `Ready` / `Drifted` / `Failed` / `Terminating`.
    /// Stringly-typed because `TrinoSchema` and `TrinoTable` don't share
    /// the same phase enum (Drifted is Table-only).
    pub phase: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CrdStatusSnapshot {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(phase: impl Into<String>) -> Self {
        Self {
            extra_columns: None,
            message: None,
            missing_columns: None,
            phase: phase.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CrdStatusSnapshot {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("extraColumns")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.optional("missingColumns")?;
        let field_3 = fields.required("phase")?;
        let rest = fields.rest()?;
        Ok(Self {
            extra_columns: field_0,
            message: field_1,
            missing_columns: field_2,
            phase: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CrdStatusSnapshot {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "extraColumns", &self.extra_columns)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "missingColumns", &self.missing_columns)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CrdStatusSnapshot {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CrdStatusSnapshot {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
