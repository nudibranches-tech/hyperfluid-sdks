// this file is @generated

/// Where a delivery goes: the same facts on the three delivery events.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionDeliveryAttemptedLog {
    pub base_branch: String,

    pub branch: String,

    pub harbor_id: uuid::Uuid,

    pub remote_url: String,

    pub requester: uuid::Uuid,

    pub run_id: uuid::Uuid,

    pub write_secret_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionDeliveryAttemptedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        base_branch: impl Into<String>,
        branch: impl Into<String>,
        harbor_id: uuid::Uuid,
        remote_url: impl Into<String>,
        requester: uuid::Uuid,
        run_id: uuid::Uuid,
        write_secret_id: uuid::Uuid,
    ) -> Self {
        Self {
            base_branch: base_branch.into(),
            branch: branch.into(),
            harbor_id,
            remote_url: remote_url.into(),
            requester,
            run_id,
            write_secret_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionDeliveryAttemptedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("base_branch")?;
        let field_1 = fields.required("branch")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("remote_url")?;
        let field_4 = fields.required("requester")?;
        let field_5 = fields.required("run_id")?;
        let field_6 = fields.required("write_secret_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_branch: field_0,
            branch: field_1,
            harbor_id: field_2,
            remote_url: field_3,
            requester: field_4,
            run_id: field_5,
            write_secret_id: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionDeliveryAttemptedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("base_branch", &self.base_branch)?;
        out.put("branch", &self.branch)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("remote_url", &self.remote_url)?;
        out.put("requester", &self.requester)?;
        out.put("run_id", &self.run_id)?;
        out.put("write_secret_id", &self.write_secret_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionDeliveryAttemptedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionDeliveryAttemptedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
