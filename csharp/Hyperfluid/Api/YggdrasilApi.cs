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

/// <summary>The <c>yggdrasil</c> operations, as <see cref="IHyperfluidClient.Yggdrasil"/> exposes them; mock it in tests.</summary>
public interface IYggdrasilApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>approval_rules</c> operations.</summary>
    IYggdrasilApprovalRulesApi ApprovalRules { get; }

    /// <summary>The <c>assist</c> operations.</summary>
    IYggdrasilAssistApi Assist { get; }

    /// <summary>The <c>builds</c> operations.</summary>
    IYggdrasilBuildsApi Builds { get; }

    /// <summary>The <c>changes</c> operations.</summary>
    IYggdrasilChangesApi Changes { get; }

    /// <summary>The <c>drafts</c> operations.</summary>
    IYggdrasilDraftsApi Drafts { get; }

    /// <summary>The <c>nodes</c> operations.</summary>
    IYggdrasilNodesApi Nodes { get; }

    /// <summary>The <c>products</c> operations.</summary>
    IYggdrasilProductsApi Products { get; }

    /// <summary>The <c>releases</c> operations.</summary>
    IYggdrasilReleasesApi Releases { get; }

    /// <summary>The <c>runs</c> operations.</summary>
    IYggdrasilRunsApi Runs { get; }

    /// <summary>The <c>settings</c> operations.</summary>
    IYggdrasilSettingsApi Settings { get; }

    /// <summary>The <c>style</c> operations.</summary>
    IYggdrasilStyleApi Style { get; }

    /// <summary>
    /// One attempt to wake an app of the organization (a Preview's, or Staging's or Production's, which
    /// may run in another harbor) before it is opened: one request to the address the operator
    /// reported for it, which wakes a Preview asleep. <c>awake</c> once the app answers with something other
    /// than a 5xx; until then the page asks again, so a person never lands on the <c>502</c> a cold start
    /// may answer. Nothing is written: the request is the one a browser would send. The app is read as
    /// the caller may read it: one they may not read is <c>unreadable</c>, never knocked on.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AppWake> WakeAppAsync(
        Guid organizationId,
        Guid harborId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The caller's teams, the Tree of the catalog (the harbor of the route) and its settings.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<Home> RetrieveHomeAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// What waits on the caller across the products of the catalog (the oldest first), each product's
    /// next step whoever takes it (the catalog's "Next" column), and the Changes whose state could not
    /// be read.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<Inbox> RetrieveInboxAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Reassign a Task to the AI or to a person, or move its status. Not an edit of the Plan.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="taskId">The <c>task_id</c> path parameter.</param>
    /// <param name="updateTaskRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PlanView> UpdatePlanTaskAsync(
        Guid organizationId,
        Guid harborId,
        Guid taskId,
        UpdateTaskRequest updateTaskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Every app of the catalog: its owner team, the version in use (or what it waits for, and for
    /// whom), who may reach it, the data it holds, what it uses, and how the version in use runs.
    /// Production's apps are read with the caller's own container-app rights.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<Portfolio> RetrievePortfolioAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The caller's newest New product in progress in this catalog, when they have one. Kept for a
    /// console that still reads the single draft: the journey reads <c>…/drafts/{draft_id}</c>.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ProductDraftSlot> RetrieveProductDraftAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Saves over the caller's newest New product in progress, or starts one. Kept for a console that
    /// still saves the single draft: the journey saves <c>…/drafts/{draft_id}</c>.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="saveProductDraftRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SavedProductDraft> UpdateProductDraftAsync(
        Guid organizationId,
        Guid harborId,
        SaveProductDraftRequest saveProductDraftRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Drops the caller's newest New product in progress. Kept for a console that still drops the
    /// single draft: the journey drops <c>…/drafts/{draft_id}</c>.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteProductDraftAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// What this environment still needs before the caller can take an app from a need to a running
    /// build, each item with its code, a sentence, whether it blocks, and whether the caller may fix
    /// it (and where): the AI model and whether its provider takes the key (the last check, at most
    /// a few minutes old: the provider is not asked on every read), the code host, the caller's right
    /// to create workstations, and a build runner or the right to create one (the Builder's
    /// preflight). Empty and <c>ready</c> when nothing is missing. A read.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SetupReadiness> RetrieveReadinessAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The templates a new product can start from, with the parts, database and volume each starts with.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<Template>> ListTemplatesAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil</c> operations, returning the status and headers of the response with its body.</summary>
public interface IYggdrasilApiWithRawResponse
{
    /// <summary>The <c>approval_rules</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilApprovalRulesApiWithRawResponse ApprovalRules { get; }

    /// <summary>The <c>assist</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilAssistApiWithRawResponse Assist { get; }

    /// <summary>The <c>builds</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilBuildsApiWithRawResponse Builds { get; }

    /// <summary>The <c>changes</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilChangesApiWithRawResponse Changes { get; }

    /// <summary>The <c>drafts</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilDraftsApiWithRawResponse Drafts { get; }

    /// <summary>The <c>nodes</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilNodesApiWithRawResponse Nodes { get; }

    /// <summary>The <c>products</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilProductsApiWithRawResponse Products { get; }

    /// <summary>The <c>releases</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilReleasesApiWithRawResponse Releases { get; }

    /// <summary>The <c>runs</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilRunsApiWithRawResponse Runs { get; }

    /// <summary>The <c>settings</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilSettingsApiWithRawResponse Settings { get; }

    /// <summary>The <c>style</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilStyleApiWithRawResponse Style { get; }

    /// <summary><see cref="IYggdrasilApi.WakeAppAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AppWake>> WakeAppAsync(
        Guid organizationId,
        Guid harborId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilApi.RetrieveHomeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<Home>> RetrieveHomeAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilApi.RetrieveInboxAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<Inbox>> RetrieveInboxAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilApi.UpdatePlanTaskAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="taskId">The <c>task_id</c> path parameter.</param>
    /// <param name="updateTaskRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PlanView>> UpdatePlanTaskAsync(
        Guid organizationId,
        Guid harborId,
        Guid taskId,
        UpdateTaskRequest updateTaskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilApi.RetrievePortfolioAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<Portfolio>> RetrievePortfolioAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilApi.RetrieveProductDraftAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ProductDraftSlot>> RetrieveProductDraftAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilApi.UpdateProductDraftAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="saveProductDraftRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SavedProductDraft>> UpdateProductDraftAsync(
        Guid organizationId,
        Guid harborId,
        SaveProductDraftRequest saveProductDraftRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilApi.DeleteProductDraftAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteProductDraftAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilApi.RetrieveReadinessAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SetupReadiness>> RetrieveReadinessAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilApi.ListTemplatesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<Template>>> ListTemplatesAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil</c> operations. Get it from <see cref="HyperfluidClient.Yggdrasil"/>.</summary>
public sealed partial class YggdrasilApi : IYggdrasilApi
{
    internal YggdrasilApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        ApprovalRules = new(transport);
        Assist = new(transport);
        Builds = new(transport);
        Changes = new(transport);
        Drafts = new(transport);
        Nodes = new(transport);
        Products = new(transport);
        Releases = new(transport);
        Runs = new(transport);
        Settings = new(transport);
        Style = new(transport);
    }

    /// <inheritdoc cref="IYggdrasilApi.WithRawResponse"/>
    public YggdrasilApiWithRawResponse WithRawResponse { get; }

    IYggdrasilApiWithRawResponse IYggdrasilApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IYggdrasilApi.ApprovalRules"/>
    public YggdrasilApprovalRulesApi ApprovalRules { get; }

    IYggdrasilApprovalRulesApi IYggdrasilApi.ApprovalRules => ApprovalRules;

    /// <inheritdoc cref="IYggdrasilApi.Assist"/>
    public YggdrasilAssistApi Assist { get; }

    IYggdrasilAssistApi IYggdrasilApi.Assist => Assist;

    /// <inheritdoc cref="IYggdrasilApi.Builds"/>
    public YggdrasilBuildsApi Builds { get; }

    IYggdrasilBuildsApi IYggdrasilApi.Builds => Builds;

    /// <inheritdoc cref="IYggdrasilApi.Changes"/>
    public YggdrasilChangesApi Changes { get; }

    IYggdrasilChangesApi IYggdrasilApi.Changes => Changes;

    /// <inheritdoc cref="IYggdrasilApi.Drafts"/>
    public YggdrasilDraftsApi Drafts { get; }

    IYggdrasilDraftsApi IYggdrasilApi.Drafts => Drafts;

    /// <inheritdoc cref="IYggdrasilApi.Nodes"/>
    public YggdrasilNodesApi Nodes { get; }

    IYggdrasilNodesApi IYggdrasilApi.Nodes => Nodes;

    /// <inheritdoc cref="IYggdrasilApi.Products"/>
    public YggdrasilProductsApi Products { get; }

    IYggdrasilProductsApi IYggdrasilApi.Products => Products;

    /// <inheritdoc cref="IYggdrasilApi.Releases"/>
    public YggdrasilReleasesApi Releases { get; }

    IYggdrasilReleasesApi IYggdrasilApi.Releases => Releases;

    /// <inheritdoc cref="IYggdrasilApi.Runs"/>
    public YggdrasilRunsApi Runs { get; }

    IYggdrasilRunsApi IYggdrasilApi.Runs => Runs;

    /// <inheritdoc cref="IYggdrasilApi.Settings"/>
    public YggdrasilSettingsApi Settings { get; }

    IYggdrasilSettingsApi IYggdrasilApi.Settings => Settings;

    /// <inheritdoc cref="IYggdrasilApi.Style"/>
    public YggdrasilStyleApi Style { get; }

    IYggdrasilStyleApi IYggdrasilApi.Style => Style;

    /// <inheritdoc/>
    public async Task<AppWake> WakeAppAsync(
        Guid organizationId,
        Guid harborId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .WakeAppAsync(organizationId, harborId, appId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<Home> RetrieveHomeAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveHomeAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<Inbox> RetrieveInboxAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveInboxAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<PlanView> UpdatePlanTaskAsync(
        Guid organizationId,
        Guid harborId,
        Guid taskId,
        UpdateTaskRequest updateTaskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdatePlanTaskAsync(organizationId, harborId, taskId, updateTaskRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<Portfolio> RetrievePortfolioAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrievePortfolioAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ProductDraftSlot> RetrieveProductDraftAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveProductDraftAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SavedProductDraft> UpdateProductDraftAsync(
        Guid organizationId,
        Guid harborId,
        SaveProductDraftRequest saveProductDraftRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateProductDraftAsync(
                organizationId,
                harborId,
                saveProductDraftRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteProductDraftAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteProductDraftAsync(organizationId, harborId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<SetupReadiness> RetrieveReadinessAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveReadinessAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<Template>> ListTemplatesAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListTemplatesAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>yggdrasil</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class YggdrasilApiWithRawResponse : IYggdrasilApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal YggdrasilApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        ApprovalRules = new(transport);
        Assist = new(transport);
        Builds = new(transport);
        Changes = new(transport);
        Drafts = new(transport);
        Nodes = new(transport);
        Products = new(transport);
        Releases = new(transport);
        Runs = new(transport);
        Settings = new(transport);
        Style = new(transport);
    }

    /// <inheritdoc cref="IYggdrasilApiWithRawResponse.ApprovalRules"/>
    public YggdrasilApprovalRulesApiWithRawResponse ApprovalRules { get; }

    IYggdrasilApprovalRulesApiWithRawResponse IYggdrasilApiWithRawResponse.ApprovalRules => ApprovalRules;

    /// <inheritdoc cref="IYggdrasilApiWithRawResponse.Assist"/>
    public YggdrasilAssistApiWithRawResponse Assist { get; }

    IYggdrasilAssistApiWithRawResponse IYggdrasilApiWithRawResponse.Assist => Assist;

    /// <inheritdoc cref="IYggdrasilApiWithRawResponse.Builds"/>
    public YggdrasilBuildsApiWithRawResponse Builds { get; }

    IYggdrasilBuildsApiWithRawResponse IYggdrasilApiWithRawResponse.Builds => Builds;

    /// <inheritdoc cref="IYggdrasilApiWithRawResponse.Changes"/>
    public YggdrasilChangesApiWithRawResponse Changes { get; }

    IYggdrasilChangesApiWithRawResponse IYggdrasilApiWithRawResponse.Changes => Changes;

    /// <inheritdoc cref="IYggdrasilApiWithRawResponse.Drafts"/>
    public YggdrasilDraftsApiWithRawResponse Drafts { get; }

    IYggdrasilDraftsApiWithRawResponse IYggdrasilApiWithRawResponse.Drafts => Drafts;

    /// <inheritdoc cref="IYggdrasilApiWithRawResponse.Nodes"/>
    public YggdrasilNodesApiWithRawResponse Nodes { get; }

    IYggdrasilNodesApiWithRawResponse IYggdrasilApiWithRawResponse.Nodes => Nodes;

    /// <inheritdoc cref="IYggdrasilApiWithRawResponse.Products"/>
    public YggdrasilProductsApiWithRawResponse Products { get; }

    IYggdrasilProductsApiWithRawResponse IYggdrasilApiWithRawResponse.Products => Products;

    /// <inheritdoc cref="IYggdrasilApiWithRawResponse.Releases"/>
    public YggdrasilReleasesApiWithRawResponse Releases { get; }

    IYggdrasilReleasesApiWithRawResponse IYggdrasilApiWithRawResponse.Releases => Releases;

    /// <inheritdoc cref="IYggdrasilApiWithRawResponse.Runs"/>
    public YggdrasilRunsApiWithRawResponse Runs { get; }

    IYggdrasilRunsApiWithRawResponse IYggdrasilApiWithRawResponse.Runs => Runs;

    /// <inheritdoc cref="IYggdrasilApiWithRawResponse.Settings"/>
    public YggdrasilSettingsApiWithRawResponse Settings { get; }

    IYggdrasilSettingsApiWithRawResponse IYggdrasilApiWithRawResponse.Settings => Settings;

    /// <inheritdoc cref="IYggdrasilApiWithRawResponse.Style"/>
    public YggdrasilStyleApiWithRawResponse Style { get; }

    IYggdrasilStyleApiWithRawResponse IYggdrasilApiWithRawResponse.Style => Style;

    /// <inheritdoc/>
    public Task<ApiResponse<AppWake>> WakeAppAsync(
        Guid organizationId,
        Guid harborId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var appIdSegment = ApiRequest.EncodePathParam(
            "app_id",
            appId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/apps/{appIdSegment}/wake",
            "yggdrasil.wake_app"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AppWake,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<Home>> RetrieveHomeAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/home",
            "yggdrasil.retrieve_home"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(request, HyperfluidJsonContext.Default.Home, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<Inbox>> RetrieveInboxAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/inbox",
            "yggdrasil.retrieve_inbox"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.Inbox,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PlanView>> UpdatePlanTaskAsync(
        Guid organizationId,
        Guid harborId,
        Guid taskId,
        UpdateTaskRequest updateTaskRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateTaskRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var taskIdSegment = ApiRequest.EncodePathParam(
            "task_id",
            taskId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/plan-tasks/{taskIdSegment}",
            "yggdrasil.update_plan_task"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateTaskRequest, HyperfluidJsonContext.Default.UpdateTaskRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PlanView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<Portfolio>> RetrievePortfolioAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/portfolio",
            "yggdrasil.retrieve_portfolio"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.Portfolio,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ProductDraftSlot>> RetrieveProductDraftAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/product-draft",
            "yggdrasil.retrieve_product_draft"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ProductDraftSlot,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SavedProductDraft>> UpdateProductDraftAsync(
        Guid organizationId,
        Guid harborId,
        SaveProductDraftRequest saveProductDraftRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(saveProductDraftRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/product-draft",
            "yggdrasil.update_product_draft"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(saveProductDraftRequest, HyperfluidJsonContext.Default.SaveProductDraftRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SavedProductDraft,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteProductDraftAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/product-draft",
            "yggdrasil.delete_product_draft"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SetupReadiness>> RetrieveReadinessAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/readiness",
            "yggdrasil.retrieve_readiness"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SetupReadiness,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<Template>>> ListTemplatesAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/templates",
            "yggdrasil.list_templates"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListTemplate,
            requestOptions,
            cancellationToken
        );
    }
}
