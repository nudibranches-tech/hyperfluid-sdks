// this file is @generated

/// The body of `PATCH …/virtual-machines/{instance_id}/desktop/channels`: the
/// channels to turn off on this desktop, for good. `false` is the only value
/// a member takes; at least one member is needed.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct OptOutOfDesktopChannelsBody {
    /// `false`: no clipboard on this desktop, whatever the organization allows.
    pub clipboard: Option<bool>,

    /// `false`: no file transfer and no shared folder on this desktop, whatever
    /// the organization allows.
    pub file_transfer: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OptOutOfDesktopChannelsBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            clipboard: None,
            file_transfer: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `clipboard`.
    #[must_use]
    pub fn clipboard(mut self, clipboard: impl Into<bool>) -> Self {
        self.clipboard = Some(clipboard.into());
        self
    }

    /// Sets `file_transfer`.
    #[must_use]
    pub fn file_transfer(mut self, file_transfer: impl Into<bool>) -> Self {
        self.file_transfer = Some(file_transfer.into());
        self
    }
}

impl crate::models::codec::Decode for OptOutOfDesktopChannelsBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("clipboard")?;
        let field_1 = fields.optional("file_transfer")?;
        let rest = fields.rest()?;
        Ok(Self {
            clipboard: field_0,
            file_transfer: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OptOutOfDesktopChannelsBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "clipboard", &self.clipboard)?;
        crate::models::codec::put_some(out, "file_transfer", &self.file_transfer)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OptOutOfDesktopChannelsBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OptOutOfDesktopChannelsBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
