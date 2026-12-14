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
/// One row of the pin ledger (append-only): which release an environment took, from which, who
/// put it there and when. A release that was in Production and is not now is Replaced.
/// </summary>
public sealed partial record PinLedgerRow
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required PinAction Action { get; init; }

    /// <summary>The <c>at</c> property.</summary>
    [JsonPropertyName("at")]
    public required DateTimeOffset At { get; init; }

    /// <summary>
    /// Absent on a row recovered from history that did not name the person.
    /// </summary>
    [JsonPropertyName("by")]
    public Guid? By { get; init; }

    /// <summary>The <c>environment</c> property.</summary>
    [JsonPropertyName("environment")]
    public required EnvironmentKind Environment { get; init; }

    /// <summary>The <c>from_number</c> property.</summary>
    [JsonPropertyName("from_number")]
    public int? FromNumber { get; init; }

    /// <summary>
    /// The release the environment ran before; absent on its first pin.
    /// </summary>
    [JsonPropertyName("from_release_id")]
    public Guid? FromReleaseId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The <c>release_id</c> property.</summary>
    [JsonPropertyName("release_id")]
    public required Guid ReleaseId { get; init; }

    /// <summary>The <c>release_number</c> property.</summary>
    [JsonPropertyName("release_number")]
    public int? ReleaseNumber { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PinLedgerRow? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(At, other.At)
        && global::Hyperfluid.Equality.Equal(By, other.By)
        && global::Hyperfluid.Equality.Equal(Environment, other.Environment)
        && global::Hyperfluid.Equality.Equal(FromNumber, other.FromNumber)
        && global::Hyperfluid.Equality.Equal(FromReleaseId, other.FromReleaseId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(ReleaseId, other.ReleaseId)
        && global::Hyperfluid.Equality.Equal(ReleaseNumber, other.ReleaseNumber)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(At));
        hash.Add(global::Hyperfluid.Equality.Hash(By));
        hash.Add(global::Hyperfluid.Equality.Hash(Environment));
        hash.Add(global::Hyperfluid.Equality.Hash(FromNumber));
        hash.Add(global::Hyperfluid.Equality.Hash(FromReleaseId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(ReleaseId));
        hash.Add(global::Hyperfluid.Equality.Hash(ReleaseNumber));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
