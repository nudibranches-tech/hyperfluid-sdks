// this file is @generated

/// A member deleted an application.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdApplicationDeletedLog {
    pub actor: uuid::Uuid,

    pub argo_instance: String,

    pub cascade: bool,

    pub harbor_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub resource_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdApplicationDeletedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor: uuid::Uuid,
        argo_instance: impl Into<String>,
        cascade: bool,
        harbor_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        resource_id: impl Into<String>,
    ) -> Self {
        Self {
            actor,
            argo_instance: argo_instance.into(),
            cascade,
            harbor_id,
            organization_id,
            resource_id: resource_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdApplicationDeletedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor")?;
        let field_1 = fields.required("argo_instance")?;
        let field_2 = fields.required("cascade")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("organization_id")?;
        let field_5 = fields.required("resource_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            argo_instance: field_1,
            cascade: field_2,
            harbor_id: field_3,
            organization_id: field_4,
            resource_id: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdApplicationDeletedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor", &self.actor)?;
        out.put("argo_instance", &self.argo_instance)?;
        out.put("cascade", &self.cascade)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdApplicationDeletedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdApplicationDeletedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
