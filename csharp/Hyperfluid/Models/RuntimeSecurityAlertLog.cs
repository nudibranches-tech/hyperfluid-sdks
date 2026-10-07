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
/// One Falco detection, after redaction, dedup and attribution — the shape
/// actually persisted. Fields Falco's <c>output_fields</c> may omit (rule
/// dependent — see falcosidekick's own docs) are <c>Option</c>; forcing them
/// non-optional would make ingestion brittle to Falco's own rule authoring.
/// </summary>
public sealed partial record RuntimeSecurityAlertLog
{
    /// <summary>The <c>container_id</c> property.</summary>
    [JsonPropertyName("container_id")]
    public string? ContainerId { get; init; }

    /// <summary>The <c>container_image</c> property.</summary>
    [JsonPropertyName("container_image")]
    public string? ContainerImage { get; init; }

    /// <summary>The <c>falco_uuid</c> property.</summary>
    [JsonPropertyName("falco_uuid")]
    public string? FalcoUuid { get; init; }

    /// <summary>The <c>first_seen</c> property.</summary>
    [JsonPropertyName("first_seen")]
    public required DateTimeOffset FirstSeen { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public Guid? HarborId { get; init; }

    /// <summary>
    /// <c>true</c> when the namespace resolver (D3) placed this alert in a
    /// platform namespace rather than a tenant one — distinct from
    /// unattributed (no organization AND <c>is_platform_namespace == false</c>).
    /// </summary>
    [JsonPropertyName("is_platform_namespace")]
    public required bool IsPlatformNamespace { get; init; }

    /// <summary>The <c>last_seen</c> property.</summary>
    [JsonPropertyName("last_seen")]
    public required DateTimeOffset LastSeen { get; init; }

    /// <summary>The <c>namespace</c> property.</summary>
    [JsonPropertyName("namespace")]
    public string? Namespace { get; init; }

    /// <summary>The <c>node</c> property.</summary>
    [JsonPropertyName("node")]
    public required string Node { get; init; }

    /// <summary>
    /// Repeats collapsed by the ingestion dedup window (D4). <c>1</c> when unique.
    /// </summary>
    [JsonPropertyName("occurrences")]
    public required int Occurrences { get; init; }

    /// <summary>
    /// Falco's rendered message, **after the D4 scrubber** — never verbatim.
    /// </summary>
    [JsonPropertyName("output")]
    public required string Output { get; init; }

    /// <summary>The <c>pod</c> property.</summary>
    [JsonPropertyName("pod")]
    public string? Pod { get; init; }

    /// <summary>The <c>priority</c> property.</summary>
    [JsonPropertyName("priority")]
    public required RuntimeAlertPriority Priority { get; init; }

    /// <summary>The <c>process</c> property.</summary>
    [JsonPropertyName("process")]
    public string? Process { get; init; }

    /// <summary>
    /// Scrubbed and length-capped before storage — see
    /// <c>runtime_security::redact</c>. Never verbatim.
    /// </summary>
    [JsonPropertyName("process_cmdline")]
    public string? ProcessCmdline { get; init; }

    /// <summary>The <c>rule</c> property.</summary>
    [JsonPropertyName("rule")]
    public required string Rule { get; init; }

    /// <summary>
    /// <c>"syscall"</c> today; <c>"k8s_audit"</c> once that plugin lands (phase 2).
    /// </summary>
    [JsonPropertyName("source")]
    public required string Source { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public required IReadOnlyList<string> Tags { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RuntimeSecurityAlertLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ContainerId, other.ContainerId)
        && global::Hyperfluid.Equality.Equal(ContainerImage, other.ContainerImage)
        && global::Hyperfluid.Equality.Equal(FalcoUuid, other.FalcoUuid)
        && global::Hyperfluid.Equality.Equal(FirstSeen, other.FirstSeen)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(IsPlatformNamespace, other.IsPlatformNamespace)
        && global::Hyperfluid.Equality.Equal(LastSeen, other.LastSeen)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(Node, other.Node)
        && global::Hyperfluid.Equality.Equal(Occurrences, other.Occurrences)
        && global::Hyperfluid.Equality.Equal(Output, other.Output)
        && global::Hyperfluid.Equality.Equal(Pod, other.Pod)
        && global::Hyperfluid.Equality.Equal(Priority, other.Priority)
        && global::Hyperfluid.Equality.Equal(Process, other.Process)
        && global::Hyperfluid.Equality.Equal(ProcessCmdline, other.ProcessCmdline)
        && global::Hyperfluid.Equality.Equal(Rule, other.Rule)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerId));
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerImage));
        hash.Add(global::Hyperfluid.Equality.Hash(FalcoUuid));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstSeen));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(IsPlatformNamespace));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSeen));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(Node));
        hash.Add(global::Hyperfluid.Equality.Hash(Occurrences));
        hash.Add(global::Hyperfluid.Equality.Hash(Output));
        hash.Add(global::Hyperfluid.Equality.Hash(Pod));
        hash.Add(global::Hyperfluid.Equality.Hash(Priority));
        hash.Add(global::Hyperfluid.Equality.Hash(Process));
        hash.Add(global::Hyperfluid.Equality.Hash(ProcessCmdline));
        hash.Add(global::Hyperfluid.Equality.Hash(Rule));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
