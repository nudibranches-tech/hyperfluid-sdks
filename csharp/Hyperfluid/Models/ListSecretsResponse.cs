// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ListSecretsResponse</c> object.</summary>
public sealed partial record ListSecretsResponse
{
    /// <summary>
    /// Immediate sub-directory names under <c>current_path</c> (single-level listings only).
    /// </summary>
    [JsonPropertyName("common_prefixes")]
    public IReadOnlyList<string>? CommonPrefixes { get; init; }

    /// <summary>
    /// The prefix the server used to compute this listing (echoed back for the UI).
    /// </summary>
    [JsonPropertyName("current_path")]
    public required string CurrentPath { get; init; }

    /// <summary>The <c>secrets</c> property.</summary>
    [JsonPropertyName("secrets")]
    public required IReadOnlyList<SecretMetadataResponse> Secrets { get; init; }

    /// <summary>
    /// Total number of secrets matching the filter, ignoring pagination.
    /// </summary>
    [JsonPropertyName("total")]
    public required long Total { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ListSecretsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CommonPrefixes, other.CommonPrefixes)
        && global::Hyperfluid.Equality.Equal(CurrentPath, other.CurrentPath)
        && global::Hyperfluid.Equality.Equal(Secrets, other.Secrets)
        && global::Hyperfluid.Equality.Equal(Total, other.Total)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CommonPrefixes));
        hash.Add(global::Hyperfluid.Equality.Hash(CurrentPath));
        hash.Add(global::Hyperfluid.Equality.Hash(Secrets));
        hash.Add(global::Hyperfluid.Equality.Hash(Total));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
