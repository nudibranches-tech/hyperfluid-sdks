// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateMedallionSchemaRequest {
    pub cdc_enabled: Option<Option<bool>>,

    pub description: Option<Option<String>>,

    pub name: String,

    pub tier: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateMedallionSchemaRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            cdc_enabled: None,
            description: None,
            name: name.into(),
            tier: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `cdc_enabled`.
    #[must_use]
    pub fn cdc_enabled(mut self, cdc_enabled: impl Into<bool>) -> Self {
        self.cdc_enabled = Some(Some(cdc_enabled.into()));
        self
    }

    /// Sends `cdc_enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_cdc_enabled(mut self) -> Self {
        self.cdc_enabled = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `tier`.
    #[must_use]
    pub fn tier(mut self, tier: impl Into<String>) -> Self {
        self.tier = Some(Some(tier.into()));
        self
    }

    /// Sends `tier` as `null`, clearing it.
    #[must_use]
    pub fn clear_tier(mut self) -> Self {
        self.tier = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateMedallionSchemaRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("cdc_enabled")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.nullable("tier")?;
        let rest = fields.rest()?;
        Ok(Self {
            cdc_enabled: field_0,
            description: field_1,
            name: field_2,
            tier: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateMedallionSchemaRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cdc_enabled", &self.cdc_enabled)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "tier", &self.tier)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateMedallionSchemaRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateMedallionSchemaRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
