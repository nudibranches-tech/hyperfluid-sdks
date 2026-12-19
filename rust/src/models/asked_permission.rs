// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct AskedPermission {
    /// The permission key a 403 named (`required_permission`).
    pub permission: String,

    /// The scope path the 403 named (`resource`); absent or blank is
    /// organization-wide.
    pub scope: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AskedPermission {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(permission: impl Into<String>) -> Self {
        Self {
            permission: permission.into(),
            scope: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `scope`.
    #[must_use]
    pub fn scope(mut self, scope: impl Into<String>) -> Self {
        self.scope = Some(Some(scope.into()));
        self
    }

    /// Sends `scope` as `null`, clearing it.
    #[must_use]
    pub fn clear_scope(mut self) -> Self {
        self.scope = Some(None);
        self
    }
}

impl crate::models::codec::Decode for AskedPermission {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("permission")?;
        let field_1 = fields.nullable("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            permission: field_0,
            scope: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AskedPermission {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("permission", &self.permission)?;
        crate::models::codec::put_some(out, "scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AskedPermission {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AskedPermission {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
