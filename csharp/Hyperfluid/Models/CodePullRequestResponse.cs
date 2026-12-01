// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CodePullRequestResponse</c> object.</summary>
public sealed partial record CodePullRequestResponse
{
    /// <summary>
    /// The working branch that was pushed.
    /// </summary>
    [JsonPropertyName("branch")]
    public required string Branch { get; init; }

    /// <summary>The <c>number</c> property.</summary>
    [JsonPropertyName("number")]
    public long? Number { get; init; }

    /// <summary>The <c>repository</c> property.</summary>
    [JsonPropertyName("repository")]
    public required string Repository { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodePullRequestResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Branch, other.Branch)
        && global::Hyperfluid.Equality.Equal(Number, other.Number)
        && global::Hyperfluid.Equality.Equal(Repository, other.Repository)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Branch));
        hash.Add(global::Hyperfluid.Equality.Hash(Number));
        hash.Add(global::Hyperfluid.Equality.Hash(Repository));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
