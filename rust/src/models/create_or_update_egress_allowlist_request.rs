// this file is @generated

/// Request body to create or fully replace an `EgressAllowlist`.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateOrUpdateEgressAllowlistRequest {
    pub description: Option<Option<String>>,

    pub display_name: Option<Option<String>>,

    /// FQDNs a referencing workstation may reach. `1..=MAX_ALLOWLIST_FQDNS`
    /// entries, each validated by `egress_rules::validate_fqdn`.
    pub fqdns: Vec<String>,

    /// Desired CRD name (must be a DNS-1123 label). When absent on create, the
    /// server derives a slug from `display_name`. Ignored on update — the path
    /// `{name}` is authoritative.
    pub name: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateOrUpdateEgressAllowlistRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fqdns: Vec<String>) -> Self {
        Self {
            description: None,
            display_name: None,
            fqdns,
            name: None,
            extra: serde_json::Map::new(),
        }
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

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(Some(display_name.into()));
        self
    }

    /// Sends `display_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_display_name(mut self) -> Self {
        self.display_name = Some(None);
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
}

impl crate::models::codec::Decode for CreateOrUpdateEgressAllowlistRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.nullable("display_name")?;
        let field_2 = fields.required("fqdns")?;
        let field_3 = fields.nullable("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            display_name: field_1,
            fqdns: field_2,
            name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateOrUpdateEgressAllowlistRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        out.put("fqdns", &self.fqdns)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateOrUpdateEgressAllowlistRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateOrUpdateEgressAllowlistRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
