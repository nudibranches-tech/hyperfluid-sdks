// this file is @generated
use super::link_port::LinkPort;

/// The service link behind an edge.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EdgeLink {
    /// When the console first registered the link. A dropped edge last seen
    /// before it predates the link.
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// `None` when an end of the link is hidden from the caller: the name would
    /// spell it.
    pub name: Option<String>,

    /// The `(port, protocol)` pairs the link opens; empty until the operator
    /// resolved them.
    pub ports: Vec<LinkPort>,

    /// The operator reports the link ready.
    pub ready: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EdgeLink {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        ports: Vec<LinkPort>,
        ready: bool,
    ) -> Self {
        Self {
            created_at,
            name: None,
            ports,
            ready,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EdgeLink {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("name")?;
        let field_2 = fields.required("ports")?;
        let field_3 = fields.required("ready")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            name: field_1,
            ports: field_2,
            ready: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EdgeLink {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        out.put("ports", &self.ports)?;
        out.put("ready", &self.ready)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EdgeLink {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EdgeLink {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
