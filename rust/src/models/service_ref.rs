// this file is @generated
use super::service_link_kind::ServiceLinkKind;

/// One endpoint of a link: a service of a known kind, referenced by name within
/// the harbor namespace the link lives in (both endpoints live there).
#[derive(Clone, Debug, PartialEq)]
pub struct ServiceRef {
    pub kind: ServiceLinkKind,

    pub name: String,

    /// Immutable UID of the endpoint object this link was authorised for. The
    /// console stamps it for an `HfVirtualMachine` or `DevWorkstation` endpoint,
    /// so a later object that reuses the name never inherits the link
    /// (`EndpointReplaced`). Absent on a link created by hand: the operator then
    /// pins the UID it first resolves in `status.resolved*Uid`.
    pub uid: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<ServiceLinkKind>, name: impl Into<String>) -> Self {
        Self {
            kind: kind.into(),
            name: name.into(),
            uid: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `uid`.
    #[must_use]
    pub fn uid(mut self, uid: impl Into<String>) -> Self {
        self.uid = Some(uid.into());
        self
    }
}

impl crate::models::codec::Decode for ServiceRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.optional("uid")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            name: field_1,
            uid: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "uid", &self.uid)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
