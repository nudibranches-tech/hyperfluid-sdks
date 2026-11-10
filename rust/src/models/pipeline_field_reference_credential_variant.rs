// this file is @generated
use super::credential_location::CredentialLocation;

/// A credential the row is *about* but must never carry: where it lives,
/// never what it is (#3691, #4002, #4237).
///
/// The row's `value` is empty for this kind — there is deliberately nothing
/// to show — and the console renders the sentence for [`CredentialLocation`]
/// from its own locale file. #4002 put those sentences in `value` as
/// backend-authored English, which an i18next console rendered verbatim; a
/// discriminator is what the console can actually translate, and it does not
/// grow a fourth hardcoded sentence the next time a credential takes this
/// path.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PipelineFieldReferenceCredentialVariant {
    pub kind: String,

    pub location: CredentialLocation,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineFieldReferenceCredentialVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(location: impl Into<CredentialLocation>) -> Self {
        Self {
            kind: "credential".into(),
            location: location.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PipelineFieldReferenceCredentialVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("location")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            location: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PipelineFieldReferenceCredentialVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("location", &self.location)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PipelineFieldReferenceCredentialVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PipelineFieldReferenceCredentialVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
