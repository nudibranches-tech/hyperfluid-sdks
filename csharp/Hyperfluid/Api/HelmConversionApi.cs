// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization.Metadata;
using System.Threading;
using System.Threading.Tasks;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>The <c>helm_conversion</c> operations, as <see cref="IHyperfluidClient.HelmConversion"/> exposes them; mock it in tests.</summary>
public interface IHelmConversionApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IHelmConversionApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>repositories</c> operations.</summary>
    IHelmConversionRepositoriesApi Repositories { get; }

    /// <summary>The <c>runs</c> operations.</summary>
    IHelmConversionRunsApi Runs { get; }

    /// <summary>The <c>settings</c> operations.</summary>
    IHelmConversionSettingsApi Settings { get; }
}

/// <summary>The <c>helm_conversion</c> operations, returning the status and headers of the response with its body.</summary>
public interface IHelmConversionApiWithRawResponse
{
    /// <summary>The <c>repositories</c> operations, returning the status and headers of the response with its body.</summary>
    IHelmConversionRepositoriesApiWithRawResponse Repositories { get; }

    /// <summary>The <c>runs</c> operations, returning the status and headers of the response with its body.</summary>
    IHelmConversionRunsApiWithRawResponse Runs { get; }

    /// <summary>The <c>settings</c> operations, returning the status and headers of the response with its body.</summary>
    IHelmConversionSettingsApiWithRawResponse Settings { get; }
}

/// <summary>The <c>helm_conversion</c> operations. Get it from <see cref="HyperfluidClient.HelmConversion"/>.</summary>
public sealed partial class HelmConversionApi : IHelmConversionApi
{
    internal HelmConversionApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Repositories = new(transport);
        Runs = new(transport);
        Settings = new(transport);
    }

    /// <inheritdoc cref="IHelmConversionApi.WithRawResponse"/>
    public HelmConversionApiWithRawResponse WithRawResponse { get; }

    IHelmConversionApiWithRawResponse IHelmConversionApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IHelmConversionApi.Repositories"/>
    public HelmConversionRepositoriesApi Repositories { get; }

    IHelmConversionRepositoriesApi IHelmConversionApi.Repositories => Repositories;

    /// <inheritdoc cref="IHelmConversionApi.Runs"/>
    public HelmConversionRunsApi Runs { get; }

    IHelmConversionRunsApi IHelmConversionApi.Runs => Runs;

    /// <inheritdoc cref="IHelmConversionApi.Settings"/>
    public HelmConversionSettingsApi Settings { get; }

    IHelmConversionSettingsApi IHelmConversionApi.Settings => Settings;
}

/// <summary>The <c>helm_conversion</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class HelmConversionApiWithRawResponse : IHelmConversionApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal HelmConversionApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Repositories = new(transport);
        Runs = new(transport);
        Settings = new(transport);
    }

    /// <inheritdoc cref="IHelmConversionApiWithRawResponse.Repositories"/>
    public HelmConversionRepositoriesApiWithRawResponse Repositories { get; }

    IHelmConversionRepositoriesApiWithRawResponse IHelmConversionApiWithRawResponse.Repositories => Repositories;

    /// <inheritdoc cref="IHelmConversionApiWithRawResponse.Runs"/>
    public HelmConversionRunsApiWithRawResponse Runs { get; }

    IHelmConversionRunsApiWithRawResponse IHelmConversionApiWithRawResponse.Runs => Runs;

    /// <inheritdoc cref="IHelmConversionApiWithRawResponse.Settings"/>
    public HelmConversionSettingsApiWithRawResponse Settings { get; }

    IHelmConversionSettingsApiWithRawResponse IHelmConversionApiWithRawResponse.Settings => Settings;
}
