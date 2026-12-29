// this file is @generated
use super::downgrade_offer::DowngradeOffer;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SyncImageSourceResponse {
    pub downgrade_available: Option<DowngradeOffer>,

    /// Identifies the sync request, compared with `lastObservedSyncRequestedAt` to know that it was
    /// handled.
    pub requested_at: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SyncImageSourceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(requested_at: impl Into<String>) -> Self {
        Self {
            downgrade_available: None,
            requested_at: requested_at.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SyncImageSourceResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("downgrade_available")?;
        let field_1 = fields.required("requested_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            downgrade_available: field_0,
            requested_at: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SyncImageSourceResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "downgrade_available", &self.downgrade_available)?;
        out.put("requested_at", &self.requested_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SyncImageSourceResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SyncImageSourceResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
