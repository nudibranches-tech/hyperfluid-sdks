// this file is @generated

/// Absent fields stay as they are.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateNodeRequest {
    pub clear_steward: Option<bool>,

    pub name: Option<Option<String>>,

    pub owner_group_id: Option<Option<uuid::Uuid>>,

    /// Moves a group or a product under this group.
    pub parent_id: Option<Option<uuid::Uuid>>,

    pub steward_group_id: Option<Option<uuid::Uuid>>,

    /// Moves a group or a product to the root.
    pub to_root: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateNodeRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            clear_steward: None,
            name: None,
            owner_group_id: None,
            parent_id: None,
            steward_group_id: None,
            to_root: None,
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

    /// Sets `parent_id`.
    #[must_use]
    pub fn parent_id(mut self, parent_id: impl Into<uuid::Uuid>) -> Self {
        self.parent_id = Some(Some(parent_id.into()));
        self
    }

    /// Sends `parent_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_parent_id(mut self) -> Self {
        self.parent_id = Some(None);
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

    /// Sets `to_root`.
    #[must_use]
    pub fn to_root(mut self, to_root: impl Into<bool>) -> Self {
        self.to_root = Some(to_root.into());
        self
    }
}

impl crate::models::codec::Decode for UpdateNodeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("clear_steward")?;
        let field_1 = fields.nullable("name")?;
        let field_2 = fields.nullable("owner_group_id")?;
        let field_3 = fields.nullable("parent_id")?;
        let field_4 = fields.nullable("steward_group_id")?;
        let field_5 = fields.optional("to_root")?;
        let rest = fields.rest()?;
        Ok(Self {
            clear_steward: field_0,
            name: field_1,
            owner_group_id: field_2,
            parent_id: field_3,
            steward_group_id: field_4,
            to_root: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateNodeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "clear_steward", &self.clear_steward)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "owner_group_id", &self.owner_group_id)?;
        crate::models::codec::put_some(out, "parent_id", &self.parent_id)?;
        crate::models::codec::put_some(out, "steward_group_id", &self.steward_group_id)?;
        crate::models::codec::put_some(out, "to_root", &self.to_root)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateNodeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateNodeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
