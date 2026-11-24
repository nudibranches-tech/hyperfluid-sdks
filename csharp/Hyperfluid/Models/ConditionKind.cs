// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ConditionKind>))]
public readonly partial record struct ConditionKind(string Value) : IStringEnum<ConditionKind>
{
    /// <summary><c>authentication_level</c></summary>
    public static ConditionKind AuthenticationLevel { get; } = new("authentication_level");

    /// <summary><c>authorization_role</c></summary>
    public static ConditionKind AuthorizationRole { get; } = new("authorization_role");

    /// <summary><c>user_interaction</c></summary>
    public static ConditionKind UserInteraction { get; } = new("user_interaction");

    /// <summary><c>system_configuration</c></summary>
    public static ConditionKind SystemConfiguration { get; } = new("system_configuration");

    /// <summary><c>network_routing</c></summary>
    public static ConditionKind NetworkRouting { get; } = new("network_routing");

    /// <summary><c>environmental_dependency</c></summary>
    public static ConditionKind EnvironmentalDependency { get; } = new("environmental_dependency");

    /// <summary><c>data_state</c></summary>
    public static ConditionKind DataState { get; } = new("data_state");

    /// <summary><c>timing_dependency</c></summary>
    public static ConditionKind TimingDependency { get; } = new("timing_dependency");

    /// <summary><c>third_party_dependency</c></summary>
    public static ConditionKind ThirdPartyDependency { get; } = new("third_party_dependency");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "authentication_level"
                or "authorization_role"
                or "user_interaction"
                or "system_configuration"
                or "network_routing"
                or "environmental_dependency"
                or "data_state"
                or "timing_dependency"
                or "third_party_dependency";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>authentication_level</c></summary>
        public const string AuthenticationLevel = "authentication_level";

        /// <summary><c>authorization_role</c></summary>
        public const string AuthorizationRole = "authorization_role";

        /// <summary><c>user_interaction</c></summary>
        public const string UserInteraction = "user_interaction";

        /// <summary><c>system_configuration</c></summary>
        public const string SystemConfiguration = "system_configuration";

        /// <summary><c>network_routing</c></summary>
        public const string NetworkRouting = "network_routing";

        /// <summary><c>environmental_dependency</c></summary>
        public const string EnvironmentalDependency = "environmental_dependency";

        /// <summary><c>data_state</c></summary>
        public const string DataState = "data_state";

        /// <summary><c>timing_dependency</c></summary>
        public const string TimingDependency = "timing_dependency";

        /// <summary><c>third_party_dependency</c></summary>
        public const string ThirdPartyDependency = "third_party_dependency";
    }

    static ConditionKind IStringEnum<ConditionKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ConditionKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
