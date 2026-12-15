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
/// The Build of the commit a run pushed.
/// </summary>
public sealed partial record InstructionBuild
{
    /// <summary>The <c>commit_sha</c> property.</summary>
    [JsonPropertyName("commit_sha")]
    public required string CommitSha { get; init; }

    /// <summary>The <c>failed</c> property.</summary>
    [JsonPropertyName("failed")]
    public required int Failed { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// The items the instruction wrote, each with what the tests say.
    /// </summary>
    [JsonPropertyName("items")]
    public required IReadOnlyList<ItemTestState> Items { get; init; }

    /// <summary>The <c>passed</c> property.</summary>
    [JsonPropertyName("passed")]
    public required int Passed { get; init; }

    /// <summary>The <c>skipped</c> property.</summary>
    [JsonPropertyName("skipped")]
    public required int Skipped { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required BuildStatus Status { get; init; }

    /// <summary>The <c>waiting</c> property.</summary>
    [JsonPropertyName("waiting")]
    public BuildWaiting? Waiting { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InstructionBuild? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CommitSha, other.CommitSha)
        && global::Hyperfluid.Equality.Equal(Failed, other.Failed)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(Passed, other.Passed)
        && global::Hyperfluid.Equality.Equal(Skipped, other.Skipped)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Waiting, other.Waiting)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CommitSha));
        hash.Add(global::Hyperfluid.Equality.Hash(Failed));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(Passed));
        hash.Add(global::Hyperfluid.Equality.Hash(Skipped));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Waiting));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
