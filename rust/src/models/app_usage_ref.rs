// this file is @generated

/// Reference to a ContainerApp that has a custom domain under this apex.
///
/// Populated by walking the org namespace's ContainerApps and matching FQDNs that
/// fall under the apex. Empty in list responses; populated on detail.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AppUsageRef {
    /// Console DB id of the ContainerApp. `None` before the operator's first reconcile.
    pub container_app_id: Option<uuid::Uuid>,

    /// Specific FQDN under this apex declared on the ContainerApp's `customDomains`.
    pub fqdn: String,

    /// Container app slug (also the CRD name in the org namespace).
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AppUsageRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fqdn: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            container_app_id: None,
            fqdn: fqdn.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AppUsageRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("containerAppId")?;
        let field_1 = fields.required("fqdn")?;
        let field_2 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            container_app_id: field_0,
            fqdn: field_1,
            name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AppUsageRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "containerAppId", &self.container_app_id)?;
        out.put("fqdn", &self.fqdn)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AppUsageRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AppUsageRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
