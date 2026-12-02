// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdCounters {
    pub failing: i32,

    pub out_of_sync: i32,

    pub paused: i32,

    pub synced: i32,

    pub total: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdCounters {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(failing: i32, out_of_sync: i32, paused: i32, synced: i32, total: i32) -> Self {
        Self {
            failing,
            out_of_sync,
            paused,
            synced,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdCounters {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("failing")?;
        let field_1 = fields.required("out_of_sync")?;
        let field_2 = fields.required("paused")?;
        let field_3 = fields.required("synced")?;
        let field_4 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            failing: field_0,
            out_of_sync: field_1,
            paused: field_2,
            synced: field_3,
            total: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdCounters {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("failing", &self.failing)?;
        out.put("out_of_sync", &self.out_of_sync)?;
        out.put("paused", &self.paused)?;
        out.put("synced", &self.synced)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdCounters {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdCounters {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
