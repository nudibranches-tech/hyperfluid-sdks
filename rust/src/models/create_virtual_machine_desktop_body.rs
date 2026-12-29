// this file is @generated

/// The channel opt-outs a desktop is created with. The
/// organization's channel rule decides what a session gets; a desktop can only
/// turn a channel off, for good.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct CreateVirtualMachineDesktopBody {
    /// `false` keeps the clipboard off on this desktop whatever the
    /// organization allows. Absent (or `true`) follows the organization's
    /// channel rule. `true` is refused with 422 `DESKTOP_POLICY_FORBIDS` while
    /// the `virtual_desktops_clipboard` security rule is off.
    pub clipboard: Option<Option<bool>>,

    /// `false` keeps file transfer and the shared folder off on this desktop
    /// whatever the organization allows. Absent (or `true`) follows the
    /// organization's channel rule. `true` is refused with 422
    /// `DESKTOP_POLICY_FORBIDS` while the `virtual_desktops_file_transfer`
    /// security rule is off.
    pub file_transfer: Option<Option<bool>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateVirtualMachineDesktopBody {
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
        self.clipboard = Some(Some(clipboard.into()));
        self
    }

    /// Sends `clipboard` as `null`, clearing it.
    #[must_use]
    pub fn clear_clipboard(mut self) -> Self {
        self.clipboard = Some(None);
        self
    }

    /// Sets `file_transfer`.
    #[must_use]
    pub fn file_transfer(mut self, file_transfer: impl Into<bool>) -> Self {
        self.file_transfer = Some(Some(file_transfer.into()));
        self
    }

    /// Sends `file_transfer` as `null`, clearing it.
    #[must_use]
    pub fn clear_file_transfer(mut self) -> Self {
        self.file_transfer = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateVirtualMachineDesktopBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("clipboard")?;
        let field_1 = fields.nullable("file_transfer")?;
        let rest = fields.rest()?;
        Ok(Self {
            clipboard: field_0,
            file_transfer: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateVirtualMachineDesktopBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "clipboard", &self.clipboard)?;
        crate::models::codec::put_some(out, "file_transfer", &self.file_transfer)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateVirtualMachineDesktopBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateVirtualMachineDesktopBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
