// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CodeSendMessageRequest</c> object.</summary>
public sealed partial record CodeSendMessageRequest
{
    /// <summary>The <c>agent</c> property.</summary>
    [JsonPropertyName("agent")]
    public string? Agent { get; init; }

    /// <summary>
    /// Files of any type already uploaded to the session's sandbox (see
    /// <c>code_upload_attachment</c>), at most 8, 25 MiB each and 50 MiB together.
    /// A file the turn's model reads natively (an image to an image model) is
    /// read back and sent to it; any other stays where it is, and the prompt
    /// names its path.
    /// </summary>
    [JsonPropertyName("attachments")]
    public IReadOnlyList<AttachmentRef>? Attachments { get; init; }

    /// <summary>
    /// A <c>command</c>-kind slash command to run with <c>content</c> as arguments.
    /// </summary>
    [JsonPropertyName("command")]
    public string? Command { get; init; }

    /// <summary>
    /// The prompt, or the arguments of <c>command</c>. May be empty when
    /// attachments are present.
    /// </summary>
    [JsonPropertyName("content")]
    public string? Content { get; init; }

    /// <summary>The <c>effort</c> property.</summary>
    [JsonPropertyName("effort")]
    public string? Effort { get; init; }

    /// <summary>
    /// The composer sends again a message Stop handed back to it. Sent to an
    /// idle agent, it goes before the messages still waiting in the queue.
    /// </summary>
    [JsonPropertyName("handed_back")]
    public bool? HandedBack { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeSendMessageRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Agent, other.Agent)
        && global::Hyperfluid.Equality.Equal(Attachments, other.Attachments)
        && global::Hyperfluid.Equality.Equal(Command, other.Command)
        && global::Hyperfluid.Equality.Equal(Content, other.Content)
        && global::Hyperfluid.Equality.Equal(Effort, other.Effort)
        && global::Hyperfluid.Equality.Equal(HandedBack, other.HandedBack)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Agent));
        hash.Add(global::Hyperfluid.Equality.Hash(Attachments));
        hash.Add(global::Hyperfluid.Equality.Hash(Command));
        hash.Add(global::Hyperfluid.Equality.Hash(Content));
        hash.Add(global::Hyperfluid.Equality.Hash(Effort));
        hash.Add(global::Hyperfluid.Equality.Hash(HandedBack));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
