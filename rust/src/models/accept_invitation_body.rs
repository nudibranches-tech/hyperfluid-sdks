// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct AcceptInvitationBody {
    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AcceptInvitationBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AcceptInvitationBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let fields = crate::models::codec::Fields::new(object);
        let rest = fields.rest()?;
        Ok(Self { extra: rest })
    }
}

impl crate::models::codec::Encode for AcceptInvitationBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AcceptInvitationBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AcceptInvitationBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
