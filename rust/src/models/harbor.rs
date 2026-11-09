// this file is @generated

/// A harbor is a collection of [DataDocks](super::datadock::Datadock)
/// Each harbor belongs to an [Org](super::org::Org)
/// Each harbor has an owner who is a [User](super::user::User)
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Harbor {
    pub id: uuid::Uuid,

    pub name: String,

    /// The Kubernetes namespace the harbor's workloads are placed in
    /// (`hf-{org}-{harbor}`, hash-truncated to 63 chars). The console derives
    /// it once when it inserts the row and stores it in `harbors.namespace`;
    /// every reader uses the stored value.
    pub namespace: String,

    pub organization_id: uuid::Uuid,

    pub owner_id: Option<uuid::Uuid>,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Harbor {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: uuid::Uuid,
        name: impl Into<String>,
        namespace: impl Into<String>,
        organization_id: uuid::Uuid,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            id,
            name: name.into(),
            namespace: namespace.into(),
            organization_id,
            owner_id: None,
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Harbor {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("namespace")?;
        let field_3 = fields.required("organization_id")?;
        let field_4 = fields.optional("owner_id")?;
        let field_5 = fields.required("slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            name: field_1,
            namespace: field_2,
            organization_id: field_3,
            owner_id: field_4,
            slug: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Harbor {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("namespace", &self.namespace)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "owner_id", &self.owner_id)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Harbor {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Harbor {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
