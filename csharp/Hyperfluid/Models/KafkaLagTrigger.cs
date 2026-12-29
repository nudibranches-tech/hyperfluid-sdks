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
/// Scales the app on the lag of a consumer group of a <c>KafkaHFService</c> of the harbor, read as one
/// of its <c>application</c> clients.
/// </summary>
public sealed partial record KafkaLagTrigger
{
    /// <summary>
    /// Lag at which the app wakes from zero replicas. Absent: the autoscaler's default.
    /// </summary>
    [JsonPropertyName("activationLagThreshold")]
    public int? ActivationLagThreshold { get; init; }

    /// <summary>
    /// Name of the <c>KafkaHFClient</c> in the app's namespace. It must belong to
    /// <c>service</c> and have the <c>application</c> role.
    /// </summary>
    [JsonPropertyName("client")]
    public required string Client { get; init; }

    /// <summary>
    /// Consumer group whose lag is measured.
    /// </summary>
    [JsonPropertyName("consumerGroup")]
    public required string ConsumerGroup { get; init; }

    /// <summary>
    /// Messages of lag per replica above which the app scales out.
    /// </summary>
    [JsonPropertyName("lagThreshold")]
    public required int LagThreshold { get; init; }

    /// <summary>
    /// Name of the <c>KafkaHFService</c> in the app's namespace.
    /// </summary>
    [JsonPropertyName("service")]
    public required string Service { get; init; }

    /// <summary>
    /// Topic the group consumes. One literal topic name, no pattern.
    /// </summary>
    [JsonPropertyName("topic")]
    public required string Topic { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaLagTrigger? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActivationLagThreshold, other.ActivationLagThreshold)
        && global::Hyperfluid.Equality.Equal(Client, other.Client)
        && global::Hyperfluid.Equality.Equal(ConsumerGroup, other.ConsumerGroup)
        && global::Hyperfluid.Equality.Equal(LagThreshold, other.LagThreshold)
        && global::Hyperfluid.Equality.Equal(Service, other.Service)
        && global::Hyperfluid.Equality.Equal(Topic, other.Topic)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActivationLagThreshold));
        hash.Add(global::Hyperfluid.Equality.Hash(Client));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsumerGroup));
        hash.Add(global::Hyperfluid.Equality.Hash(LagThreshold));
        hash.Add(global::Hyperfluid.Equality.Hash(Service));
        hash.Add(global::Hyperfluid.Equality.Hash(Topic));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
