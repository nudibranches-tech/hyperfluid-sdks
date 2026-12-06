// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The typed body of a request.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(RequestPayloadConverter))]
public abstract partial record RequestPayload
{
    private RequestPayload() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>permission</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Permission(RequestPayloadPermissionVariant Value) : RequestPayload
    {
        /// <inheritdoc/>
        public override string Kind => "permission";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Permission"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RequestPayload(RequestPayloadPermissionVariant value) => new Permission(value);

    /// <summary>The <c>approval_rule_change</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ApprovalRuleChange(RequestPayloadApprovalRuleChangeVariant Value) : RequestPayload
    {
        /// <inheritdoc/>
        public override string Kind => "approval_rule_change";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ApprovalRuleChange"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RequestPayload(RequestPayloadApprovalRuleChangeVariant value) =>
        new ApprovalRuleChange(value);

    /// <summary>The <c>feature</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Feature(RequestPayloadFeatureVariant Value) : RequestPayload
    {
        /// <inheritdoc/>
        public override string Kind => "feature";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Feature"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RequestPayload(RequestPayloadFeatureVariant value) => new Feature(value);

    /// <summary>The <c>quota</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Quota(RequestPayloadQuotaVariant Value) : RequestPayload
    {
        /// <inheritdoc/>
        public override string Kind => "quota";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Quota"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RequestPayload(RequestPayloadQuotaVariant value) => new Quota(value);

    /// <summary>The <c>llm_key_limit</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record LlmKeyLimit(RequestPayloadLlmKeyLimitVariant Value) : RequestPayload
    {
        /// <inheritdoc/>
        public override string Kind => "llm_key_limit";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="LlmKeyLimit"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RequestPayload(RequestPayloadLlmKeyLimitVariant value) => new LlmKeyLimit(value);

    /// <summary>The <c>role_change</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RoleChange(RequestPayloadRoleChangeVariant Value) : RequestPayload
    {
        /// <inheritdoc/>
        public override string Kind => "role_change";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RoleChange"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RequestPayload(RequestPayloadRoleChangeVariant value) => new RoleChange(value);

    /// <summary>The <c>service_account_access</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ServiceAccountAccess(RequestPayloadServiceAccountAccessVariant Value) : RequestPayload
    {
        /// <inheritdoc/>
        public override string Kind => "service_account_access";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ServiceAccountAccess"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator RequestPayload(RequestPayloadServiceAccountAccessVariant value) =>
        new ServiceAccountAccess(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : RequestPayload
    {
        /// <inheritdoc/>
        public override string Kind => Tag;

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

internal sealed class RequestPayloadConverter : JsonConverter<RequestPayload>
{
    public override RequestPayload Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "permission" => new RequestPayload.Permission(
                Json.Deserialize<RequestPayloadPermissionVariant>(root, options)
            ),
            "approval_rule_change" => new RequestPayload.ApprovalRuleChange(
                Json.Deserialize<RequestPayloadApprovalRuleChangeVariant>(root, options)
            ),
            "feature" => new RequestPayload.Feature(Json.Deserialize<RequestPayloadFeatureVariant>(root, options)),
            "quota" => new RequestPayload.Quota(Json.Deserialize<RequestPayloadQuotaVariant>(root, options)),
            "llm_key_limit" => new RequestPayload.LlmKeyLimit(
                Json.Deserialize<RequestPayloadLlmKeyLimitVariant>(root, options)
            ),
            "role_change" => new RequestPayload.RoleChange(
                Json.Deserialize<RequestPayloadRoleChangeVariant>(root, options)
            ),
            "service_account_access" => new RequestPayload.ServiceAccountAccess(
                Json.Deserialize<RequestPayloadServiceAccountAccessVariant>(root, options)
            ),
            var tag => new RequestPayload.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, RequestPayload value, JsonSerializerOptions options)
    {
        if (value is RequestPayload.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case RequestPayload.Permission variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RequestPayload.ApprovalRuleChange variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RequestPayload.Feature variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RequestPayload.Quota variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RequestPayload.LlmKeyLimit variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RequestPayload.RoleChange variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case RequestPayload.ServiceAccountAccess variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
