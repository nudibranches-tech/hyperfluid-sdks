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
/// What the runs say about one Example of a Spec version.
/// </summary>
public sealed partial record ExampleState
{
    /// <summary>The <c>check</c> property.</summary>
    [JsonPropertyName("check")]
    public ExampleCheck? Check { get; init; }

    /// <summary>The <c>evidence</c> property.</summary>
    [JsonPropertyName("evidence")]
    public required ExampleEvidence Evidence { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// The release of Preview the run was made against.
    /// </summary>
    [JsonPropertyName("release")]
    public int? Release { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required CheckState State { get; init; }

    /// <summary>The <c>test</c> property.</summary>
    [JsonPropertyName("test")]
    public ExampleTest? Test { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ExampleState? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Check, other.Check)
        && global::Hyperfluid.Equality.Equal(Evidence, other.Evidence)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Release, other.Release)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(Test, other.Test)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Check));
        hash.Add(global::Hyperfluid.Equality.Hash(Evidence));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Release));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(Test));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
