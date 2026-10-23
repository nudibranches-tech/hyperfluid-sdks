// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TestGitCredentialResponse</c> object.</summary>
public sealed partial record TestGitCredentialResponse
{
    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public ImageSourceError? Error { get; init; }

    /// <summary>The <c>ok</c> property.</summary>
    [JsonPropertyName("ok")]
    public required bool Ok { get; init; }

    /// <summary>
    /// Repositories the token can read.
    /// </summary>
    [JsonPropertyName("repository_count")]
    public long? RepositoryCount { get; init; }

    /// <summary>
    /// More repositories exist than were counted.
    /// </summary>
    [JsonPropertyName("truncated")]
    public required bool Truncated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TestGitCredentialResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Ok, other.Ok)
        && global::Hyperfluid.Equality.Equal(RepositoryCount, other.RepositoryCount)
        && global::Hyperfluid.Equality.Equal(Truncated, other.Truncated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Ok));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Truncated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
