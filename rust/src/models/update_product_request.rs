// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateProductRequest {
    pub clear_steward: Option<bool>,

    pub name: Option<Option<String>>,

    pub owner_group_id: Option<Option<uuid::Uuid>>,

    /// Production's harbor, under the same rule.
    pub production_harbor_id: Option<Option<uuid::Uuid>>,

    /// Preview's harbor: only the catalog's own, the one every environment is in. Any other is
    /// refused with 409 `harbor_not_in_catalog` (ADR-0060 D12).
    pub staging_harbor_id: Option<Option<uuid::Uuid>>,

    pub steward_group_id: Option<Option<uuid::Uuid>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateProductRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            clear_steward: None,
            name: None,
            owner_group_id: None,
            production_harbor_id: None,
            staging_harbor_id: None,
            steward_group_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `clear_steward`.
    #[must_use]
    pub fn clear_steward(mut self, clear_steward: impl Into<bool>) -> Self {
        self.clear_steward = Some(clear_steward.into());
        self
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(Some(name.into()));
        self
    }

    /// Sends `name` as `null`, clearing it.
    #[must_use]
    pub fn clear_name(mut self) -> Self {
        self.name = Some(None);
        self
    }

    /// Sets `owner_group_id`.
    #[must_use]
    pub fn owner_group_id(mut self, owner_group_id: impl Into<uuid::Uuid>) -> Self {
        self.owner_group_id = Some(Some(owner_group_id.into()));
        self
    }

    /// Sends `owner_group_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_owner_group_id(mut self) -> Self {
        self.owner_group_id = Some(None);
        self
    }

    /// Sets `production_harbor_id`.
    #[must_use]
    pub fn production_harbor_id(mut self, production_harbor_id: impl Into<uuid::Uuid>) -> Self {
        self.production_harbor_id = Some(Some(production_harbor_id.into()));
        self
    }

    /// Sends `production_harbor_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_production_harbor_id(mut self) -> Self {
        self.production_harbor_id = Some(None);
        self
    }

    /// Sets `staging_harbor_id`.
    #[must_use]
    pub fn staging_harbor_id(mut self, staging_harbor_id: impl Into<uuid::Uuid>) -> Self {
        self.staging_harbor_id = Some(Some(staging_harbor_id.into()));
        self
    }

    /// Sends `staging_harbor_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_staging_harbor_id(mut self) -> Self {
        self.staging_harbor_id = Some(None);
        self
    }

    /// Sets `steward_group_id`.
    #[must_use]
    pub fn steward_group_id(mut self, steward_group_id: impl Into<uuid::Uuid>) -> Self {
        self.steward_group_id = Some(Some(steward_group_id.into()));
        self
    }

    /// Sends `steward_group_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_steward_group_id(mut self) -> Self {
        self.steward_group_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateProductRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("clear_steward")?;
        let field_1 = fields.nullable("name")?;
        let field_2 = fields.nullable("owner_group_id")?;
        let field_3 = fields.nullable("production_harbor_id")?;
        let field_4 = fields.nullable("staging_harbor_id")?;
        let field_5 = fields.nullable("steward_group_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            clear_steward: field_0,
            name: field_1,
            owner_group_id: field_2,
            production_harbor_id: field_3,
            staging_harbor_id: field_4,
            steward_group_id: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateProductRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "clear_steward", &self.clear_steward)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "owner_group_id", &self.owner_group_id)?;
        crate::models::codec::put_some(out, "production_harbor_id", &self.production_harbor_id)?;
        crate::models::codec::put_some(out, "staging_harbor_id", &self.staging_harbor_id)?;
        crate::models::codec::put_some(out, "steward_group_id", &self.steward_group_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateProductRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateProductRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
