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
/// One <c>PUT</c> of the whole file to <c>upload_url</c>.
/// </summary>
public sealed partial record ManagedPostgresqlImportUploadSimpleVariant
{
    /// <summary>The <c>upload_type</c> property.</summary>
    [JsonPropertyName("upload_type")]
    public string UploadType { get; init; } = "simple";

    /// <summary>The <c>upload_url</c> property.</summary>
    [JsonPropertyName("upload_url")]
    public required string UploadUrl { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManagedPostgresqlImportUploadSimpleVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(UploadType, other.UploadType)
        && global::Hyperfluid.Equality.Equal(UploadUrl, other.UploadUrl)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(UploadType));
        hash.Add(global::Hyperfluid.Equality.Hash(UploadUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
