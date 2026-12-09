// this file is @generated
use super::change_ref::ChangeRef;

/// The draft chore Change "Preview upgrade" opened, and the run of its one Task.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignUpgrade {
    pub change: ChangeRef,

    pub from: String,

    pub run_id: uuid::Uuid,

    pub to: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignUpgrade {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        change: ChangeRef,
        from: impl Into<String>,
        run_id: uuid::Uuid,
        to: impl Into<String>,
    ) -> Self {
        Self {
            change,
            from: from.into(),
            run_id,
            to: to.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignUpgrade {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("change")?;
        let field_1 = fields.required("from")?;
        let field_2 = fields.required("run_id")?;
        let field_3 = fields.required("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            change: field_0,
            from: field_1,
            run_id: field_2,
            to: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignUpgrade {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("change", &self.change)?;
        out.put("from", &self.from)?;
        out.put("run_id", &self.run_id)?;
        out.put("to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignUpgrade {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignUpgrade {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
