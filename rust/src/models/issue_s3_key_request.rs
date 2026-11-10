// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct IssueS3KeyRequest {
    pub label: Option<Option<String>>,

    /// Without this a re-issue returns the same credential: a derived key is a
    /// pure function of `(ring, tenant, subject, epoch)`.
    pub rotate: Option<bool>,

    pub service_account_id: uuid::Uuid,

    pub zone_id: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IssueS3KeyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(service_account_id: uuid::Uuid) -> Self {
        Self {
            label: None,
            rotate: None,
            service_account_id,
            zone_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `label`.
    #[must_use]
    pub fn label(mut self, label: impl Into<String>) -> Self {
        self.label = Some(Some(label.into()));
        self
    }

    /// Sends `label` as `null`, clearing it.
    #[must_use]
    pub fn clear_label(mut self) -> Self {
        self.label = Some(None);
        self
    }

    /// Sets `rotate`.
    #[must_use]
    pub fn rotate(mut self, rotate: impl Into<bool>) -> Self {
        self.rotate = Some(rotate.into());
        self
    }

    /// Sets `zone_id`.
    #[must_use]
    pub fn zone_id(mut self, zone_id: impl Into<String>) -> Self {
        self.zone_id = Some(Some(zone_id.into()));
        self
    }

    /// Sends `zone_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_zone_id(mut self) -> Self {
        self.zone_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for IssueS3KeyRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("label")?;
        let field_1 = fields.optional("rotate")?;
        let field_2 = fields.required("service_account_id")?;
        let field_3 = fields.nullable("zone_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            label: field_0,
            rotate: field_1,
            service_account_id: field_2,
            zone_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IssueS3KeyRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "label", &self.label)?;
        crate::models::codec::put_some(out, "rotate", &self.rotate)?;
        out.put("service_account_id", &self.service_account_id)?;
        crate::models::codec::put_some(out, "zone_id", &self.zone_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IssueS3KeyRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IssueS3KeyRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
