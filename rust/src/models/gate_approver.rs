// this file is @generated

/// A person whose approval counts.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GateApprover {
    pub at: chrono::DateTime<chrono::Utc>,

    pub name: String,

    pub user_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GateApprover {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        at: chrono::DateTime<chrono::Utc>,
        name: impl Into<String>,
        user_id: uuid::Uuid,
    ) -> Self {
        Self {
            at,
            name: name.into(),
            user_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GateApprover {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            name: field_1,
            user_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GateApprover {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        out.put("name", &self.name)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GateApprover {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GateApprover {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
