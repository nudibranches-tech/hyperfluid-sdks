// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RestartRow</c> object.</summary>
public sealed partial record RestartRow
{
    /// <summary>The <c>container</c> property.</summary>
    [JsonPropertyName("container")]
    public required string Container { get; init; }

    /// <summary>The <c>exit_code</c> property.</summary>
    [JsonPropertyName("exit_code")]
    public int? ExitCode { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required WorkloadKind Kind { get; init; }

    /// <summary>The <c>last_termination_reason</c> property.</summary>
    [JsonPropertyName("last_termination_reason")]
    public string? LastTerminationReason { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>namespace</c> property.</summary>
    [JsonPropertyName("namespace")]
    public required string Namespace { get; init; }

    /// <summary>The <c>pod</c> property.</summary>
    [JsonPropertyName("pod")]
    public required string Pod { get; init; }

    /// <summary>The <c>restart_count</c> property.</summary>
    [JsonPropertyName("restart_count")]
    public required int RestartCount { get; init; }

    /// <summary>The <c>restarts_1h</c> property.</summary>
    [JsonPropertyName("restarts_1h")]
    public long? Restarts1h { get; init; }

    /// <summary>The <c>restarts_24h</c> property.</summary>
    [JsonPropertyName("restarts_24h")]
    public long? Restarts24h { get; init; }

    /// <summary>The <c>waiting_reason</c> property.</summary>
    [JsonPropertyName("waiting_reason")]
    public string? WaitingReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RestartRow? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Container, other.Container)
        && global::Hyperfluid.Equality.Equal(ExitCode, other.ExitCode)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(LastTerminationReason, other.LastTerminationReason)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(Pod, other.Pod)
        && global::Hyperfluid.Equality.Equal(RestartCount, other.RestartCount)
        && global::Hyperfluid.Equality.Equal(Restarts1h, other.Restarts1h)
        && global::Hyperfluid.Equality.Equal(Restarts24h, other.Restarts24h)
        && global::Hyperfluid.Equality.Equal(WaitingReason, other.WaitingReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Container));
        hash.Add(global::Hyperfluid.Equality.Hash(ExitCode));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(LastTerminationReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(Pod));
        hash.Add(global::Hyperfluid.Equality.Hash(RestartCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Restarts1h));
        hash.Add(global::Hyperfluid.Equality.Hash(Restarts24h));
        hash.Add(global::Hyperfluid.Equality.Hash(WaitingReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
