// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(AuditLogEventConverter))]
public abstract partial record AuditLogEvent
{
    private AuditLogEvent() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>data_dock_opa_evaluation</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record DataDockOpaEvaluation(AuditLogEventDataDockOpaEvaluationVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "data_dock_opa_evaluation";
    }

    /// <summary>The <c>security_decision</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SecurityDecision(AuditLogEventSecurityDecisionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "security_decision";
    }

    /// <summary>The <c>console_authz_decision</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ConsoleAuthzDecision(AuditLogEventConsoleAuthzDecisionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "console_authz_decision";
    }

    /// <summary>The <c>s3_gateway_decision</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record S3GatewayDecision(AuditLogEventS3GatewayDecisionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "s3_gateway_decision";
    }

    /// <summary>The <c>s3_gateway_session_issued</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record S3GatewaySessionIssued(AuditLogEventS3GatewaySessionIssuedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "s3_gateway_session_issued";
    }

    /// <summary>The <c>s3_gateway_gate_denied</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record S3GatewayGateDenied(AuditLogEventS3GatewayGateDeniedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "s3_gateway_gate_denied";
    }

    /// <summary>The <c>authz_organization_policy_revoked</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AuthzOrganizationPolicyRevoked(AuditLogEventAuthzOrganizationPolicyRevokedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "authz_organization_policy_revoked";
    }

    /// <summary>The <c>authz_break_glass_used</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AuthzBreakGlassUsed(AuditLogEventAuthzBreakGlassUsedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "authz_break_glass_used";
    }

    /// <summary>The <c>platform_admin_action</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record PlatformAdminAction(AuditLogEventPlatformAdminActionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "platform_admin_action";
    }

    /// <summary>The <c>runtime_security_alert</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RuntimeSecurityAlert(AuditLogEventRuntimeSecurityAlertVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "runtime_security_alert";
    }

    /// <summary>The <c>trino_query_completed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record TrinoQueryCompleted(AuditLogEventTrinoQueryCompletedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "trino_query_completed";
    }

    /// <summary>The <c>workstation_agent_request</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record WorkstationAgentRequest(AuditLogEventWorkstationAgentRequestVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "workstation_agent_request";
    }

    /// <summary>The <c>workstation_terminal_command</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record WorkstationTerminalCommand(AuditLogEventWorkstationTerminalCommandVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "workstation_terminal_command";
    }

    /// <summary>The <c>workstation_preview_session</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record WorkstationPreviewSession(AuditLogEventWorkstationPreviewSessionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "workstation_preview_session";
    }

    /// <summary>The <c>managed_postgresql_import_created</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ManagedPostgresqlImportCreated(AuditLogEventManagedPostgresqlImportCreatedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "managed_postgresql_import_created";
    }

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => Tag;

        /// <inheritdoc/>
        public bool Equals(Unrecognized? other) =>
            other is not null
            && base.Equals(other)
            && Tag == other.Tag
            && global::Hyperfluid.Equality.Equal(Raw, other.Raw);

        /// <inheritdoc/>
        public override int GetHashCode() => HashCode.Combine(base.GetHashCode(), Tag);
    }
}

internal sealed class AuditLogEventConverter : JsonConverter<AuditLogEvent>
{
    public override AuditLogEvent Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "data_dock_opa_evaluation" => new AuditLogEvent.DataDockOpaEvaluation(
                Json.Deserialize<AuditLogEventDataDockOpaEvaluationVariant>(root, options)
            ),
            "security_decision" => new AuditLogEvent.SecurityDecision(
                Json.Deserialize<AuditLogEventSecurityDecisionVariant>(root, options)
            ),
            "console_authz_decision" => new AuditLogEvent.ConsoleAuthzDecision(
                Json.Deserialize<AuditLogEventConsoleAuthzDecisionVariant>(root, options)
            ),
            "s3_gateway_decision" => new AuditLogEvent.S3GatewayDecision(
                Json.Deserialize<AuditLogEventS3GatewayDecisionVariant>(root, options)
            ),
            "s3_gateway_session_issued" => new AuditLogEvent.S3GatewaySessionIssued(
                Json.Deserialize<AuditLogEventS3GatewaySessionIssuedVariant>(root, options)
            ),
            "s3_gateway_gate_denied" => new AuditLogEvent.S3GatewayGateDenied(
                Json.Deserialize<AuditLogEventS3GatewayGateDeniedVariant>(root, options)
            ),
            "authz_organization_policy_revoked" => new AuditLogEvent.AuthzOrganizationPolicyRevoked(
                Json.Deserialize<AuditLogEventAuthzOrganizationPolicyRevokedVariant>(root, options)
            ),
            "authz_break_glass_used" => new AuditLogEvent.AuthzBreakGlassUsed(
                Json.Deserialize<AuditLogEventAuthzBreakGlassUsedVariant>(root, options)
            ),
            "platform_admin_action" => new AuditLogEvent.PlatformAdminAction(
                Json.Deserialize<AuditLogEventPlatformAdminActionVariant>(root, options)
            ),
            "runtime_security_alert" => new AuditLogEvent.RuntimeSecurityAlert(
                Json.Deserialize<AuditLogEventRuntimeSecurityAlertVariant>(root, options)
            ),
            "trino_query_completed" => new AuditLogEvent.TrinoQueryCompleted(
                Json.Deserialize<AuditLogEventTrinoQueryCompletedVariant>(root, options)
            ),
            "workstation_agent_request" => new AuditLogEvent.WorkstationAgentRequest(
                Json.Deserialize<AuditLogEventWorkstationAgentRequestVariant>(root, options)
            ),
            "workstation_terminal_command" => new AuditLogEvent.WorkstationTerminalCommand(
                Json.Deserialize<AuditLogEventWorkstationTerminalCommandVariant>(root, options)
            ),
            "workstation_preview_session" => new AuditLogEvent.WorkstationPreviewSession(
                Json.Deserialize<AuditLogEventWorkstationPreviewSessionVariant>(root, options)
            ),
            "managed_postgresql_import_created" => new AuditLogEvent.ManagedPostgresqlImportCreated(
                Json.Deserialize<AuditLogEventManagedPostgresqlImportCreatedVariant>(root, options)
            ),
            var tag => new AuditLogEvent.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, AuditLogEvent value, JsonSerializerOptions options)
    {
        if (value is AuditLogEvent.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case AuditLogEvent.DataDockOpaEvaluation variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.SecurityDecision variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ConsoleAuthzDecision variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.S3GatewayDecision variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.S3GatewaySessionIssued variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.S3GatewayGateDenied variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AuthzOrganizationPolicyRevoked variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AuthzBreakGlassUsed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.PlatformAdminAction variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.RuntimeSecurityAlert variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.TrinoQueryCompleted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.WorkstationAgentRequest variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.WorkstationTerminalCommand variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.WorkstationPreviewSession variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ManagedPostgresqlImportCreated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
