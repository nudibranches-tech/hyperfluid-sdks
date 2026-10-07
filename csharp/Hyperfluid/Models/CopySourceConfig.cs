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
/// Copy pipeline source configuration (Import API)
/// </summary>
public sealed partial record CopySourceConfig
{
    /// <summary>The <c>extra_filter</c> property.</summary>
    [JsonPropertyName("extra_filter")]
    public ImportApiExtraFilter? ExtraFilter { get; init; }

    /// <summary>
    /// Import API Key for authentication
    /// </summary>
    [JsonPropertyName("import_api_key")]
    public required string ImportApiKey { get; init; }

    /// <summary>
    /// Import API URL (source endpoint)
    /// </summary>
    [JsonPropertyName("import_api_url")]
    public required string ImportApiUrl { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CopySourceConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ExtraFilter, other.ExtraFilter)
        && global::Hyperfluid.Equality.Equal(ImportApiKey, other.ImportApiKey)
        && global::Hyperfluid.Equality.Equal(ImportApiUrl, other.ImportApiUrl)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ExtraFilter));
        hash.Add(global::Hyperfluid.Equality.Hash(ImportApiKey));
        hash.Add(global::Hyperfluid.Equality.Hash(ImportApiUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
