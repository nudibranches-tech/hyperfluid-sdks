// this file is @generated
use super::volume_backup_input::VolumeBackupInput;

/// Partial update of a workstation's inference settings. Every field is
/// optional; only present fields are applied to the CR `spec.inference`.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateDevWorkstationRequest {
    /// Provider-qualified opencode model id to default to. When present (even
    /// empty), replaces the workstation's default model; an empty string clears
    /// it so the entrypoint's curated default applies again.
    pub inference_model: Option<Option<String>>,

    /// Inference provider: `sapience` (in-cluster LLMaaS), `openrouter`
    /// (external), or `claude` (Claude Code as the workstation agent). When
    /// present, replaces the workstation's provider.
    pub inference_provider: Option<Option<String>>,

    /// Id of a Passe Partout secret of type `plaintext` holding the OpenRouter
    /// API key. When present, replaces the workstation's key secret reference.
    pub openrouter_key_secret_id: Option<Option<uuid::Uuid>>,

    pub volume_backup: Option<Option<VolumeBackupInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDevWorkstationRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            inference_model: None,
            inference_provider: None,
            openrouter_key_secret_id: None,
            volume_backup: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `inference_model`.
    #[must_use]
    pub fn inference_model(mut self, inference_model: impl Into<String>) -> Self {
        self.inference_model = Some(Some(inference_model.into()));
        self
    }

    /// Sends `inference_model` as `null`, clearing it.
    #[must_use]
    pub fn clear_inference_model(mut self) -> Self {
        self.inference_model = Some(None);
        self
    }

    /// Sets `inference_provider`.
    #[must_use]
    pub fn inference_provider(mut self, inference_provider: impl Into<String>) -> Self {
        self.inference_provider = Some(Some(inference_provider.into()));
        self
    }

    /// Sends `inference_provider` as `null`, clearing it.
    #[must_use]
    pub fn clear_inference_provider(mut self) -> Self {
        self.inference_provider = Some(None);
        self
    }

    /// Sets `openrouter_key_secret_id`.
    #[must_use]
    pub fn openrouter_key_secret_id(
        mut self,
        openrouter_key_secret_id: impl Into<uuid::Uuid>,
    ) -> Self {
        self.openrouter_key_secret_id = Some(Some(openrouter_key_secret_id.into()));
        self
    }

    /// Sends `openrouter_key_secret_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_openrouter_key_secret_id(mut self) -> Self {
        self.openrouter_key_secret_id = Some(None);
        self
    }

    /// Sets `volume_backup`.
    #[must_use]
    pub fn volume_backup(mut self, volume_backup: impl Into<VolumeBackupInput>) -> Self {
        self.volume_backup = Some(Some(volume_backup.into()));
        self
    }

    /// Sends `volume_backup` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_backup(mut self) -> Self {
        self.volume_backup = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateDevWorkstationRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("inference_model")?;
        let field_1 = fields.nullable("inference_provider")?;
        let field_2 = fields.nullable("openrouter_key_secret_id")?;
        let field_3 = fields.nullable("volume_backup")?;
        let rest = fields.rest()?;
        Ok(Self {
            inference_model: field_0,
            inference_provider: field_1,
            openrouter_key_secret_id: field_2,
            volume_backup: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateDevWorkstationRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "inference_model", &self.inference_model)?;
        crate::models::codec::put_some(out, "inference_provider", &self.inference_provider)?;
        crate::models::codec::put_some(
            out,
            "openrouter_key_secret_id",
            &self.openrouter_key_secret_id,
        )?;
        crate::models::codec::put_some(out, "volume_backup", &self.volume_backup)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateDevWorkstationRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateDevWorkstationRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
