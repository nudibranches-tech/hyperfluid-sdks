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
/// Result of adding a repository to a workstation.
/// </summary>
public sealed partial record AddWorkstationRepositoryResponse
{
    /// <summary>
    /// Whether the repository was cloned into the running pod straight away.
    /// <c>false</c> means the workstation was not running (or the clone failed, e.g.
    /// egress down) — the declared state is saved either way and the entrypoint
    /// clones it on the pod's next start.
    /// </summary>
    [JsonPropertyName("cloned")]
    public required bool Cloned { get; init; }

    /// <summary>
    /// Clone failure detail when <c>cloned</c> is false and the pod was reachable.
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>repository</c> property.</summary>
    [JsonPropertyName("repository")]
    public required WorkstationRepositoryResponse Repository { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AddWorkstationRepositoryResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Cloned, other.Cloned)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Repository, other.Repository)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Cloned));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Repository));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
