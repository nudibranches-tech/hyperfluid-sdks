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
/// Whose credential made the call. The console resolves the organization and
/// the actor from it.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(AuditCredentialConverter))]
public abstract partial record AuditCredential
{
    private AuditCredential() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>api_key</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ApiKey(AuditCredentialApiKeyVariant Value) : AuditCredential
    {
        /// <inheritdoc/>
        public override string Type => "api_key";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ApiKey"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditCredential(AuditCredentialApiKeyVariant value) => new ApiKey(value);

    /// <summary>The <c>service_account</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ServiceAccount(AuditCredentialServiceAccountVariant Value) : AuditCredential
    {
        /// <inheritdoc/>
        public override string Type => "service_account";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ServiceAccount"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditCredential(AuditCredentialServiceAccountVariant value) =>
        new ServiceAccount(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : AuditCredential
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

internal sealed class AuditCredentialConverter : JsonConverter<AuditCredential>
{
    public override AuditCredential Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "api_key" => new AuditCredential.ApiKey(Json.Deserialize<AuditCredentialApiKeyVariant>(root, options)),
            "service_account" => new AuditCredential.ServiceAccount(
                Json.Deserialize<AuditCredentialServiceAccountVariant>(root, options)
            ),
            var tag => new AuditCredential.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, AuditCredential value, JsonSerializerOptions options)
    {
        if (value is AuditCredential.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case AuditCredential.ApiKey variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditCredential.ServiceAccount variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
