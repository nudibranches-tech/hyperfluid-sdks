// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<McpCallReason>))]
public readonly partial record struct McpCallReason(string Value) : IStringEnum<McpCallReason>
{
    /// <summary><c>write_tools_off</c></summary>
    public static McpCallReason WriteToolsOff { get; } = new("write_tools_off");

    /// <summary><c>needs_review</c></summary>
    public static McpCallReason NeedsReview { get; } = new("needs_review");

    /// <summary><c>tool_not_approved</c></summary>
    public static McpCallReason ToolNotApproved { get; } = new("tool_not_approved");

    /// <summary><c>tool_not_enabled</c></summary>
    public static McpCallReason ToolNotEnabled { get; } = new("tool_not_enabled");

    /// <summary><c>caller_not_allowed</c></summary>
    public static McpCallReason CallerNotAllowed { get; } = new("caller_not_allowed");

    /// <summary><c>certification_missing</c></summary>
    public static McpCallReason CertificationMissing { get; } = new("certification_missing");

    /// <summary><c>limit_reached</c></summary>
    public static McpCallReason LimitReached { get; } = new("limit_reached");

    /// <summary><c>arguments_too_large</c></summary>
    public static McpCallReason ArgumentsTooLarge { get; } = new("arguments_too_large");

    /// <summary><c>request_not_accepted</c></summary>
    public static McpCallReason RequestNotAccepted { get; } = new("request_not_accepted");

    /// <summary><c>data_tags_not_accepted</c></summary>
    public static McpCallReason DataTagsNotAccepted { get; } = new("data_tags_not_accepted");

    /// <summary><c>server_suspended</c></summary>
    public static McpCallReason ServerSuspended { get; } = new("server_suspended");

    /// <summary><c>server_not_ready</c></summary>
    public static McpCallReason ServerNotReady { get; } = new("server_not_ready");

    /// <summary><c>gateway_unavailable</c></summary>
    public static McpCallReason GatewayUnavailable { get; } = new("gateway_unavailable");

    /// <summary><c>gateway_stopped</c></summary>
    public static McpCallReason GatewayStopped { get; } = new("gateway_stopped");

    /// <summary><c>tool_error</c></summary>
    public static McpCallReason ToolError { get; } = new("tool_error");

    /// <summary><c>server_error</c></summary>
    public static McpCallReason ServerError { get; } = new("server_error");

    /// <summary><c>server_unreachable</c></summary>
    public static McpCallReason ServerUnreachable { get; } = new("server_unreachable");

    /// <summary><c>connection_lost</c></summary>
    public static McpCallReason ConnectionLost { get; } = new("connection_lost");

    /// <summary><c>invalid_answer</c></summary>
    public static McpCallReason InvalidAnswer { get; } = new("invalid_answer");

    /// <summary><c>result_too_large</c></summary>
    public static McpCallReason ResultTooLarge { get; } = new("result_too_large");

    /// <summary><c>no_answer_in_time</c></summary>
    public static McpCallReason NoAnswerInTime { get; } = new("no_answer_in_time");

    /// <summary><c>caller_left</c></summary>
    public static McpCallReason CallerLeft { get; } = new("caller_left");

    /// <summary><c>no_outcome_recorded</c></summary>
    public static McpCallReason NoOutcomeRecorded { get; } = new("no_outcome_recorded");

    /// <summary><c>other</c></summary>
    public static McpCallReason Other { get; } = new("other");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "write_tools_off"
                or "needs_review"
                or "tool_not_approved"
                or "tool_not_enabled"
                or "caller_not_allowed"
                or "certification_missing"
                or "limit_reached"
                or "arguments_too_large"
                or "request_not_accepted"
                or "data_tags_not_accepted"
                or "server_suspended"
                or "server_not_ready"
                or "gateway_unavailable"
                or "gateway_stopped"
                or "tool_error"
                or "server_error"
                or "server_unreachable"
                or "connection_lost"
                or "invalid_answer"
                or "result_too_large"
                or "no_answer_in_time"
                or "caller_left"
                or "no_outcome_recorded"
                or "other";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>write_tools_off</c></summary>
        public const string WriteToolsOff = "write_tools_off";

        /// <summary><c>needs_review</c></summary>
        public const string NeedsReview = "needs_review";

        /// <summary><c>tool_not_approved</c></summary>
        public const string ToolNotApproved = "tool_not_approved";

        /// <summary><c>tool_not_enabled</c></summary>
        public const string ToolNotEnabled = "tool_not_enabled";

        /// <summary><c>caller_not_allowed</c></summary>
        public const string CallerNotAllowed = "caller_not_allowed";

        /// <summary><c>certification_missing</c></summary>
        public const string CertificationMissing = "certification_missing";

        /// <summary><c>limit_reached</c></summary>
        public const string LimitReached = "limit_reached";

        /// <summary><c>arguments_too_large</c></summary>
        public const string ArgumentsTooLarge = "arguments_too_large";

        /// <summary><c>request_not_accepted</c></summary>
        public const string RequestNotAccepted = "request_not_accepted";

        /// <summary><c>data_tags_not_accepted</c></summary>
        public const string DataTagsNotAccepted = "data_tags_not_accepted";

        /// <summary><c>server_suspended</c></summary>
        public const string ServerSuspended = "server_suspended";

        /// <summary><c>server_not_ready</c></summary>
        public const string ServerNotReady = "server_not_ready";

        /// <summary><c>gateway_unavailable</c></summary>
        public const string GatewayUnavailable = "gateway_unavailable";

        /// <summary><c>gateway_stopped</c></summary>
        public const string GatewayStopped = "gateway_stopped";

        /// <summary><c>tool_error</c></summary>
        public const string ToolError = "tool_error";

        /// <summary><c>server_error</c></summary>
        public const string ServerError = "server_error";

        /// <summary><c>server_unreachable</c></summary>
        public const string ServerUnreachable = "server_unreachable";

        /// <summary><c>connection_lost</c></summary>
        public const string ConnectionLost = "connection_lost";

        /// <summary><c>invalid_answer</c></summary>
        public const string InvalidAnswer = "invalid_answer";

        /// <summary><c>result_too_large</c></summary>
        public const string ResultTooLarge = "result_too_large";

        /// <summary><c>no_answer_in_time</c></summary>
        public const string NoAnswerInTime = "no_answer_in_time";

        /// <summary><c>caller_left</c></summary>
        public const string CallerLeft = "caller_left";

        /// <summary><c>no_outcome_recorded</c></summary>
        public const string NoOutcomeRecorded = "no_outcome_recorded";

        /// <summary><c>other</c></summary>
        public const string Other = "other";
    }

    static McpCallReason IStringEnum<McpCallReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator McpCallReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
