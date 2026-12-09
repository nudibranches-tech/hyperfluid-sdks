// this file is @generated
use super::{data_note::DataNote, pin_ledger_row::PinLedgerRow};

/// One move of the deployment history: a pin of the ledger, with what it did to the data.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DeploymentEvent {
    /// What moving from the release the environment ran to this one did to the data (from the Spec
    /// of each); empty on a first pin; absent when a Spec could not be read.
    pub data: Option<Vec<DataNote>>,

    pub pin: PinLedgerRow,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeploymentEvent {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(pin: PinLedgerRow) -> Self {
        Self {
            data: None,
            pin,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DeploymentEvent {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("data")?;
        let field_1 = fields.required("pin")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            pin: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DeploymentEvent {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "data", &self.data)?;
        out.put("pin", &self.pin)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DeploymentEvent {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DeploymentEvent {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
