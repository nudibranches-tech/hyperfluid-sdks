// this file is @generated

/// Audit payload for a console-mediated reveal of a Ceph RGW tenant-owner
/// key. The actor is the enclosing request's `oauth_id`: the caller for an
/// externally-authenticated read, or a fixed system actor for the internal
/// router (see `handlers::secrets::read_secret_value`'s `SYSTEM_REVEAL_ACTOR`).
///
/// Never carries the secret's value, key id or any other secret material —
/// only what identifies which entry was revealed and, when resolvable, which
/// harbor it belongs to.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ObjectStorageOwnerKeyRevealedLog {
    /// Parsed from the secret's `harbor-id=<uuid>` tag
    /// (`harbor_binding_reconciler.rs`'s `owner_secret_id_tag`). `None` when
    /// the tag is absent or unparsable — the reveal is still recorded, just
    /// without a harbor attribution, rather than silently skipped.
    pub harbor_id: Option<uuid::Uuid>,

    /// Secret-Manager id of the revealed entry.
    pub secret_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectStorageOwnerKeyRevealedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(secret_id: uuid::Uuid) -> Self {
        Self {
            harbor_id: None,
            secret_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ObjectStorageOwnerKeyRevealedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("harbor_id")?;
        let field_1 = fields.required("secret_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor_id: field_0,
            secret_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ObjectStorageOwnerKeyRevealedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("secret_id", &self.secret_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ObjectStorageOwnerKeyRevealedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ObjectStorageOwnerKeyRevealedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
