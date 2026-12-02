// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionDeliveryFailedLog {
    /// The closed delivery error code.
    pub code: String,

    pub harbor_id: uuid::Uuid,

    pub run_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionDeliveryFailedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(code: impl Into<String>, harbor_id: uuid::Uuid, run_id: uuid::Uuid) -> Self {
        Self {
            code: code.into(),
            harbor_id,
            run_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionDeliveryFailedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("code")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("run_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            code: field_0,
            harbor_id: field_1,
            run_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionDeliveryFailedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("code", &self.code)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("run_id", &self.run_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionDeliveryFailedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionDeliveryFailedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
