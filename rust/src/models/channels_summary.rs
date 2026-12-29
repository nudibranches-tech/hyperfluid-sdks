// this file is @generated
use super::{
    audio_channel_summary::AudioChannelSummary, clipboard_channel_summary::ClipboardChannelSummary,
    display_channel_summary::DisplayChannelSummary, drive_channel_summary::DriveChannelSummary,
    file_channel_summary::FileChannelSummary,
};

/// What a session may do with each channel, and why not:
/// the viewer shows a control only for `allowed`, and says why otherwise.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ChannelsSummary {
    pub audio: AudioChannelSummary,

    pub clipboard: ClipboardChannelSummary,

    pub display: DisplayChannelSummary,

    pub drive: DriveChannelSummary,

    pub file: FileChannelSummary,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChannelsSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        audio: AudioChannelSummary,
        clipboard: ClipboardChannelSummary,
        display: DisplayChannelSummary,
        drive: DriveChannelSummary,
        file: FileChannelSummary,
    ) -> Self {
        Self {
            audio,
            clipboard,
            display,
            drive,
            file,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChannelsSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("audio")?;
        let field_1 = fields.required("clipboard")?;
        let field_2 = fields.required("display")?;
        let field_3 = fields.required("drive")?;
        let field_4 = fields.required("file")?;
        let rest = fields.rest()?;
        Ok(Self {
            audio: field_0,
            clipboard: field_1,
            display: field_2,
            drive: field_3,
            file: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChannelsSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("audio", &self.audio)?;
        out.put("clipboard", &self.clipboard)?;
        out.put("display", &self.display)?;
        out.put("drive", &self.drive)?;
        out.put("file", &self.file)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChannelsSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChannelsSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
